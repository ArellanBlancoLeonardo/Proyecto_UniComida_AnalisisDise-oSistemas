package com.unicomida.dao;

import com.unicomida.model.Pedido;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public interface PedidoDAO {
    int registrar(Pedido pedido) throws SQLException;

    BigDecimal registrarPago(int idPedido, String metodo) throws SQLException;

    List<Pedido> listarActivosParaCocina() throws SQLException;

    void actualizarEstado(int idPedido, String nuevoEstado) throws SQLException;
}