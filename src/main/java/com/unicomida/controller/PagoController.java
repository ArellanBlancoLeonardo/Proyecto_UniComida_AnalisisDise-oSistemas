package com.unicomida.controller;

import com.unicomida.service.PedidoService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/pago")
public class PagoController extends HttpServlet {
    private final PedidoService pedidoService = new PedidoService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int idPedido = Integer.parseInt(req.getParameter("idPedido"));
            String metodo = req.getParameter("metodo");

            BigDecimal monto = pedidoService.registrarPago(idPedido, metodo);
            req.setAttribute("idPedido", idPedido);
            req.setAttribute("totalPedido", monto);
            req.setAttribute("pagoConfirmado", "Pago registrado vía " + metodo + ".");
            req.getRequestDispatcher("/confirmacion.jsp").forward(req, resp);
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/confirmacion.jsp").forward(req, resp);
        }
    }
}