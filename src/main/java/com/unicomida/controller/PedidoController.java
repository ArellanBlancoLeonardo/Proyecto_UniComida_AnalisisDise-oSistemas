package com.unicomida.controller;

import com.unicomida.model.DetallePedido;
import com.unicomida.model.Pedido;
import com.unicomida.service.PedidoService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/pedido")
public class PedidoController extends HttpServlet {
    private final PedidoService pedidoService = new PedidoService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String rawUsuario = req.getParameter("idUsuario");
            int idUsuario = (rawUsuario == null || rawUsuario.isBlank()) ? 1 : Integer.parseInt(rawUsuario);
            String[] prodIds = req.getParameterValues("idProducto");
            String[] cantidades = req.getParameterValues("cantidad");

            Pedido pedido = new Pedido();
            pedido.setIdUsuario(idUsuario);

            if (prodIds != null && cantidades != null) {
                for (int i = 0; i < prodIds.length; i++) {
                    int cant = Integer.parseInt(cantidades[i]);
                    if (cant > 0) {
                        DetallePedido det = new DetallePedido();
                        det.setIdProducto(Integer.parseInt(prodIds[i]));
                        det.setCantidad(cant);
                        pedido.getDetalles().add(det);
                    }
                }
            }

            int idGenerado = pedidoService.registrarPedido(pedido);
            req.setAttribute("idPedido", idGenerado);
            req.setAttribute("totalPedido", pedido.getTotal());
            req.getRequestDispatcher("/confirmacion.jsp").forward(req, resp);
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/carrito.jsp").forward(req, resp);
        }
    }
}