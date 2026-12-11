<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.unicomida.model.Producto" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>UniComida — Menú del Día</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
    <header>
        <h1>UniComida — Comedor Universitario</h1>
        <button id="btnAccesibilidad" type="button" aria-pressed="false">
            A+ Texto Grande / Alto Contraste
        </button>
    </header>
    <div id="estadoAccesibilidad" class="sr-only" aria-live="polite"></div>

    <nav aria-label="Navegación principal">
        <a href="${pageContext.request.contextPath}/menu">Menú</a>
        <a href="${pageContext.request.contextPath}/carrito.jsp">Carrito</a>
        <a href="${pageContext.request.contextPath}/cocina">Panel Cocina</a>
    </nav>

    <main>
        <h2>Platos disponibles</h2>
        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="error" role="alert"><%= error %></div>
        <%
            }
            List<Producto> productos = (List<Producto>) request.getAttribute("productos");
        %>
        <div class="grid">
        <%
            if (productos != null && !productos.isEmpty()) {
                for (Producto p : productos) {
        %>
            <article class="card">
                <h3><%= p.getNombre() %></h3>
                <p>Precio: S/ <strong><%= p.getPrecio() %></strong></p>
                <p>Stock disponible: <strong><%= p.getStock() %></strong></p>
                <button type="button"
                        onclick="agregarItem(<%= p.getIdProducto() %>, '<%= p.getNombre().replace("'", "\\'") %>', <%= p.getPrecio() %>)">
                    Agregar al carrito
                </button>
            </article>
        <%
                }
            } else {
        %>
            <p>No hay productos cargados. Abre <a href="${pageContext.request.contextPath}/menu">/menu</a> o revisa la base de datos.</p>
        <%
            }
        %>
        </div>
    </main>

    <script src="${pageContext.request.contextPath}/js/accesibilidad.js"></script>
    <script>
        function agregarItem(idProducto, nombre, precio) {
            const carrito = JSON.parse(sessionStorage.getItem("unicomida_carrito") || "[]");
            const existente = carrito.find(item => item.idProducto === idProducto);
            if (existente) {
                existente.cantidad += 1;
            } else {
                carrito.push({ idProducto, nombre, precio, cantidad: 1 });
            }
            sessionStorage.setItem("unicomida_carrito", JSON.stringify(carrito));
            alert("Agregado: " + nombre);
        }
    </script>
</body>
</html>