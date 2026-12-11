package com.unicomida.service;

import com.unicomida.dao.PedidoDAO;
import com.unicomida.dao.PedidoDAOImpl;
import com.unicomida.dao.ProductoDAO;
import com.unicomida.dao.ProductoDAOImpl;
import com.unicomida.model.DetallePedido;
import com.unicomida.model.Pedido;
import com.unicomida.model.Producto;
import java.math.BigDecimal;
import java.util.List;

public class PedidoService {
    private final PedidoDAO pedidoDAO = new PedidoDAOImpl();
    private final ProductoDAO productoDAO = new ProductoDAOImpl();

    public List<Producto> obtenerMenuDisponible() throws Exception {
        return productoDAO.listarDisponibles();
    }

    public int registrarPedido(Pedido pedido) throws Exception {
        if (pedido == null || pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe contener al menos un producto.");
        }
        BigDecimal total = BigDecimal.ZERO;
        for (DetallePedido d : pedido.getDetalles()) {
            if (d.getCantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad de cada producto debe ser mayor a cero.");
            }
            Producto prodBD = productoDAO.buscarPorId(d.getIdProducto());
            if (prodBD == null) {
                throw new IllegalArgumentException("Producto no encontrado: " + d.getIdProducto());
            }
            if (prodBD.getStock() < d.getCantidad()) {
                throw new IllegalArgumentException("Stock insuficiente para " + prodBD.getNombre());
            }
            d.setNombreProducto(prodBD.getNombre());
            d.setPrecioUnitario(prodBD.getPrecio());
            total = total.add(d.calcularSubtotal());
        }
        pedido.setTotal(total);
        pedido.setEstado("CREADO");
        return pedidoDAO.registrar(pedido);
    }

    public BigDecimal registrarPago(int idPedido, String metodo) throws Exception {
        if (idPedido <= 0) {
            throw new IllegalArgumentException("Pedido inválido.");
        }
        return pedidoDAO.registrarPago(idPedido, metodo);
    }

    public List<Pedido> listarPedidosCocina() throws Exception {
        return pedidoDAO.listarActivosParaCocina();
    }

    public void avanzarEstadoCocina(int idPedido, String estadoActual) throws Exception {
        String siguiente;
        switch (estadoActual) {
            case "CREADO":
            case "PAGADO":
                siguiente = "EN_PREPARACION";
                break;
            case "EN_PREPARACION":
                siguiente = "LISTO";
                break;
            case "LISTO":
                siguiente = "ENTREGADO";
                break;
            default:
                siguiente = "ENTREGADO";
        }
        pedidoDAO.actualizarEstado(idPedido, siguiente);
    }
}