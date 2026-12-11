<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>UniComida — Confirmar Pedido</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
    <header>
        <h1>Tu Pedido — UniComida</h1>
        <button id="btnAccesibilidad" type="button" aria-pressed="false">
            A+ Texto Grande / Alto Contraste
        </button>
    </header>
    <div id="estadoAccesibilidad" aria-live="polite"></div>

    <nav aria-label="Navegación principal">
        <a href="${pageContext.request.contextPath}/menu">Volver al Menú</a>
        <a href="${pageContext.request.contextPath}/cocina">Panel Cocina</a>
    </nav>

    <main>
        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="error" role="alert"><%= error %></div>
        <%
            }
        %>

        <form action="${pageContext.request.contextPath}/pedido" method="post" id="formPedido">
            <label for="idUsuario">ID de Usuario (Comensal):</label>
            <input type="number" id="idUsuario" name="idUsuario" value="1" min="1" required>

            <div id="itemsContainer" class="grid" style="margin: 16px 0;"></div>

            <button type="submit" onclick="sessionStorage.removeItem('unicomida_carrito')">
                Confirmar Pedido
            </button>
        </form>
    </main>

    <script src="${pageContext.request.contextPath}/js/accesibilidad.js"></script>
    <script>
        (function () {
            const cont = document.getElementById("itemsContainer");
            const carrito = JSON.parse(sessionStorage.getItem("unicomida_carrito") || "[]");
            if (carrito.length === 0) {
                cont.innerHTML = "<p>Tu carrito está vacío. Ve al menú para agregar platos.</p>";
                return;
            }
            carrito.forEach((item, idx) => {
                const div = document.createElement("div");
                div.className = "card";
                div.innerHTML =
                    "<h3>" + item.nombre + "</h3>" +
                    "<p>Precio unitario: S/ " + item.precio + "</p>" +
                    "<input type='hidden' name='idProducto' value='" + item.idProducto + "'>" +
                    "<label for='cant_" + idx + "'>Cantidad:</label>" +
                    "<input id='cant_" + idx + "' type='number' name='cantidad' min='1' value='" + item.cantidad + "' required>";
                cont.appendChild(div);
            });
        })();
    </script>
</body>
</html>