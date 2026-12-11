package com.unicomida.controller;

import com.unicomida.service.PedidoService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/cocina")
public class CocinaController extends HttpServlet {
    private final PedidoService pedidoService = new PedidoService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("pedidos", pedidoService.listarPedidosCocina());
            req.getRequestDispatcher("/cocina.jsp").forward(req, resp);
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/cocina.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int idPedido = Integer.parseInt(req.getParameter("idPedido"));
            String estadoActual = req.getParameter("estadoActual");
            pedidoService.avanzarEstadoCocina(idPedido, estadoActual);
            resp.sendRedirect(req.getContextPath() + "/cocina");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            doGet(req, resp);
        }
    }
}