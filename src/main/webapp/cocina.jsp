<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.unicomida.model.Pedido" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>UniComida — Panel de Cocina</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
    <header>
        <h1>Panel de Cocina — Comandas Activas</h1>
        <button id="btnAccesibilidad" type="button" aria-pressed="false">
            A+ Texto Grande / Alto Contraste
        </button>
    </header>
    <div id="estadoAccesibilidad" aria-live="polite"></div>

    <nav aria-label="Navegación principal">
        <a href="${pageContext.request.contextPath}/menu">Menú</a>
        <a href="${pageContext.request.contextPath}/cocina">Actualizar Cola</a>
    </nav>

    <main>
        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="error" role="alert"><%= error %></div>
        <%
            }
            List<Pedido> pedidos = (List<Pedido>) request.getAttribute("pedidos");
        %>
        <div class="grid">
        <%
            if (pedidos != null && !pedidos.isEmpty()) {
                for (Pedido p : pedidos) {
        %>
            <article class="card">
                <h3>Pedido #<%= p.getIdPedido() %></h3>
                <p>Estado actual: <strong><%= p.getEstado() %></strong></p>
                <p>Total: <strong>S/ <%= p.getTotal() %></strong></p>
                <form action="${pageContext.request.contextPath}/cocina" method="post">
                    <input type="hidden" name="idPedido" value="<%= p.getIdPedido() %>">
                    <input type="hidden" name="estadoActual" value="<%= p.getEstado() %>">
                    <button type="submit">Avanzar Estado</button>
                </form>
            </article>
        <%
                }
            } else {
        %>
            <p>No hay pedidos activos en este momento.</p>
        <%
            }
        %>
        </div>
    </main>

    <script src="${pageContext.request.contextPath}/js/accesibilidad.js"></script>
</body>
</html>