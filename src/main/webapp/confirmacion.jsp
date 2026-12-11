<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>UniComida — Confirmación de Pedido</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
    <header>
        <h1>Estado del Pedido</h1>
        <button id="btnAccesibilidad" type="button" aria-pressed="false">
            A+ Texto Grande / Alto Contraste
        </button>
    </header>
    <div id="estadoAccesibilidad" aria-live="polite"></div>

    <nav aria-label="Navegación principal">
        <a href="${pageContext.request.contextPath}/menu">Nuevo Pedido</a>
        <a href="${pageContext.request.contextPath}/cocina">Ver en Cocina</a>
    </nav>

    <main>
        <%
            String error = (String) request.getAttribute("error");
            String pagoConfirmado = (String) request.getAttribute("pagoConfirmado");
            Object idPedido = request.getAttribute("idPedido");
            Object totalPedido = request.getAttribute("totalPedido");
            if (error != null) {
        %>
            <div class="error" role="alert"><%= error %></div>
        <%
            }
            if (pagoConfirmado != null) {
        %>
            <div class="aviso" role="status"><%= pagoConfirmado %></div>
        <%
            }
            if (idPedido != null) {
        %>
            <div class="card">
                <h2>Pedido #<%= idPedido %> registrado</h2>
                <p>Total a pagar: <strong>S/ <%= totalPedido %></strong></p>

                <form action="${pageContext.request.contextPath}/pago" method="post">
                    <input type="hidden" name="idPedido" value="<%= idPedido %>">
                    <label for="metodo">Método de pago:</label>
                    <select id="metodo" name="metodo">
                        <option value="YAPE">Yape</option>
                        <option value="PLIN">Plin</option>
                        <option value="EFECTIVO">Efectivo</option>
                        <option value="TARJETA">Tarjeta</option>
                    </select>
                    <button type="submit">Registrar Pago</button>
                </form>
            </div>
        <%
            }
        %>
    </main>

    <script src="${pageContext.request.contextPath}/js/accesibilidad.js"></script>
</body>
</html>