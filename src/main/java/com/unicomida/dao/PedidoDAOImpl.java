package com.unicomida.dao;

import com.unicomida.model.DetallePedido;
import com.unicomida.model.Pedido;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAOImpl implements PedidoDAO {
    @Override
    public int registrar(Pedido p) throws SQLException {
        String sqlPedido = "INSERT INTO pedido (id_usuario, estado, total) VALUES (?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, subtotal) VALUES (?, ?, ?, ?)";
        String sqlStock = "UPDATE producto SET stock = stock - ? WHERE id_producto = ? AND stock >= ?";

        try (Connection cn = ConexionBD.getConexion()) {
            cn.setAutoCommit(false);
            try (PreparedStatement ps = cn.prepareStatement(sqlPedido, new String[] { "id_pedido" })) {
                ps.setInt(1, p.getIdUsuario());
                ps.setString(2, p.getEstado());
                ps.setBigDecimal(3, p.getTotal());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        p.setIdPedido(rs.getInt(1));
                    }
                }

                try (PreparedStatement pd = cn.prepareStatement(sqlDetalle);
                        PreparedStatement pu = cn.prepareStatement(sqlStock)) {
                    for (DetallePedido d : p.getDetalles()) {
                        pd.setInt(1, p.getIdPedido());
                        pd.setInt(2, d.getIdProducto());
                        pd.setInt(3, d.getCantidad());
                        pd.setBigDecimal(4, d.getSubtotal());
                        pd.addBatch();

                        pu.setInt(1, d.getCantidad());
                        pu.setInt(2, d.getIdProducto());
                        pu.setInt(3, d.getCantidad());
                        pu.addBatch();
                    }
                    pd.executeBatch();
                    int[] updated = pu.executeBatch();
                    for (int rows : updated) {
                        if (rows == Statement.EXECUTE_FAILED || rows == 0) {
                            throw new SQLException("Stock insuficiente para completar el pedido.");
                        }
                    }
                }

                cn.commit();
                return p.getIdPedido();
            } catch (SQLException e) {
                cn.rollback();
                throw e;
            }
        }
    }

    @Override
    public BigDecimal registrarPago(int idPedido, String metodo) throws SQLException {
        // El monto sale de la base de datos, nunca del navegador
        String sqlBuscar = "SELECT total, estado FROM pedido WHERE id_pedido = ? FOR UPDATE";
        String sqlPagado = "SELECT 1 FROM pago WHERE id_pedido = ?";
        String sqlPago = "INSERT INTO pago (id_pedido, metodo, monto) VALUES (?, ?, ?)";
        String sqlEstado = "UPDATE pedido SET estado = 'PAGADO' WHERE id_pedido = ? AND estado = 'CREADO'";
        try (Connection cn = ConexionBD.getConexion()) {
            cn.setAutoCommit(false);
            try (PreparedStatement pb = cn.prepareStatement(sqlBuscar);
                    PreparedStatement pg = cn.prepareStatement(sqlPagado);
                    PreparedStatement pp = cn.prepareStatement(sqlPago);
                    PreparedStatement pe = cn.prepareStatement(sqlEstado)) {
                pb.setInt(1, idPedido);
                BigDecimal total;
                try (ResultSet rs = pb.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Pedido no encontrado: " + idPedido);
                    }
                    total = rs.getBigDecimal("total");
                }
                pg.setInt(1, idPedido);
                try (ResultSet rs = pg.executeQuery()) {
                    if (rs.next()) {
                        throw new SQLException("El pedido " + idPedido + " ya fue pagado.");
                    }
                }
                pp.setInt(1, idPedido);
                pp.setString(2, metodo);
                pp.setBigDecimal(3, total);
                pp.executeUpdate();

                pe.setInt(1, idPedido);
                pe.executeUpdate();
                cn.commit();
                return total;
            } catch (SQLException e) {
                cn.rollback();
                throw e;
            }
        }
    }

    @Override
    public List<Pedido> listarActivosParaCocina() throws SQLException {
        String sql = "SELECT id_pedido, id_usuario, fecha, estado, total FROM pedido WHERE estado IN ('CREADO','PAGADO','EN_PREPARACION','LISTO') ORDER BY id_pedido ASC";
        List<Pedido> lista = new ArrayList<>();
        try (Connection cn = ConexionBD.getConexion();
                PreparedStatement ps = cn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("id_pedido"));
                p.setIdUsuario(rs.getInt("id_usuario"));
                Timestamp ts = rs.getTimestamp("fecha");
                if (ts != null) {
                    p.setFecha(ts.toLocalDateTime());
                }
                p.setEstado(rs.getString("estado"));
                p.setTotal(rs.getBigDecimal("total"));
                lista.add(p);
            }
        }
        return lista;
    }

    @Override
    public void actualizarEstado(int idPedido, String nuevoEstado) throws SQLException {
        String sql = "UPDATE pedido SET estado = ? WHERE id_pedido = ?";
        try (Connection cn = ConexionBD.getConexion();
                PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, idPedido);
            ps.executeUpdate();
        }
    }
}