package com.unicomida.dao;

import com.unicomida.model.Producto;
import java.sql.SQLException;
import java.util.List;

public interface ProductoDAO {
    List<Producto> listarDisponibles() throws SQLException;

    Producto buscarPorId(int idProducto) throws SQLException;
}