<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FireControl - Monitoreo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Diseño.css">
</head>
<body>
<header class="encabezado"><div class="contenedor navegacion"><div class="logo">FireControl</div>
<nav><a href="${pageContext.request.contextPath}/index.html">Inicio</a>
<a href="${pageContext.request.contextPath}/apartamentos">Monitoreo</a>
<a href="${pageContext.request.contextPath}/reportes.html">Reportes</a></nav></div></header>
<main><section class="seccion-monitoreo"><div class="contenedor">
    <div class="encabezado-modulo"><div><h1>Monitoreo de viviendas</h1>
        <p>Consulta las viviendas registradas y el estado de sus dispositivos de detección.</p></div>
        <a href="${pageContext.request.contextPath}/formulario-vivienda.jsp" class="boton">Registrar vivienda</a></div>
    <c:if test="${requestScope.registroExitoso}"><p class="estado activo" role="status">La vivienda y su dispositivo se registraron correctamente.</p></c:if>
    <div class="resumen-monitoreo">
        <div class="tarjeta"><h2><c:out value="${requestScope.totalApartamentos}"/></h2><p>Viviendas registradas</p></div>
        <div class="tarjeta"><h2><c:out value="${requestScope.totalDispositivos}"/></h2><p>Dispositivos activos</p></div>
        <div class="tarjeta"><h2><c:out value="${requestScope.totalAlertas}" default="0"/></h2><p>Alertas activas</p></div>
    </div>
    <div class="lista-viviendas"><h2>Viviendas registradas</h2>
    <div class="filtros-reportes"><input type="search" id="buscar-vivienda" placeholder="Buscar por vivienda o residente" aria-label="Buscar vivienda o residente">
        <select id="filtro-estado" aria-label="Filtrar por estado"><option value="todos">Todos los estados</option><option value="activo">Activas</option><option value="inactivo">Inactivas</option></select></div>
    <table><thead><tr><th>Vivienda</th><th>Residente</th><th>Dispositivo</th><th>Estado</th><th>Código</th></tr></thead>
    <tbody>
    <c:forEach var="apartamento" items="${requestScope.apartamentos}">
        <tr><td><c:out value="${apartamento.ubicacion}"/></td>
            <td><c:out value="${apartamento.residente}"/></td>
            <td><c:out value="${apartamento.tipoDispositivo}"/></td>
            <td><span class="estado ${apartamento.estado}"><c:out value="${apartamento.estado}"/></span></td>
            <td><c:out value="${apartamento.codigoDispositivo}"/></td></tr>
    </c:forEach>
    <c:if test="${empty requestScope.apartamentos}"><tr><td colspan="5">No hay viviendas registradas. Utiliza el botón «Registrar vivienda» para agregar la primera.</td></tr></c:if>
    </tbody></table><p id="mensaje-viviendas" role="status" aria-live="polite"></p>
    </div>
</div></section></main>
<footer class="pie"><p>© 2026 FireControl - Sistema de monitoreo contra incendios</p></footer>
<script>
const buscador = document.getElementById('buscar-vivienda');
const filtro = document.getElementById('filtro-estado');
const filas = [...document.querySelectorAll('.lista-viviendas tbody tr')];
function filtrar() {
  const texto = buscador.value.toLocaleLowerCase('es');
  let visibles = 0;
  filas.forEach(fila => {
    const contenido = fila.textContent.toLocaleLowerCase('es');
    const estado = fila.querySelector('.estado');
    const coincideTexto = contenido.includes(texto);
    const coincideEstado = filtro.value === 'todos' || (estado && estado.classList.contains(filtro.value));
    const mostrar = coincideTexto && coincideEstado;
    fila.hidden = !mostrar;
    if (mostrar && estado) visibles++;
  });
  document.getElementById('mensaje-viviendas').textContent = visibles ? `Viviendas encontradas: ${visibles}` : 'No se encontraron viviendas con esos criterios.';
}
buscador.addEventListener('input', filtrar); filtro.addEventListener('change', filtrar);
</script>
</body></html>
