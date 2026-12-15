<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FireControl - Registrar vivienda</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Diseño.css">
</head>
<body>
<header class="encabezado"><div class="contenedor navegacion">
    <div class="logo">FireControl</div>
    <nav><a href="${pageContext.request.contextPath}/index.html">Inicio</a>
         <a href="${pageContext.request.contextPath}/apartamentos">Monitoreo</a>
         <a href="${pageContext.request.contextPath}/reportes.html">Reportes</a></nav>
</div></header>
<main><section class="seccion-formulario"><div class="contenedor">
    <a href="${pageContext.request.contextPath}/apartamentos" class="enlace-regreso">Volver a monitoreo</a>
    <div class="formulario-contenedor">
        <h1>Registrar vivienda</h1>
        <p>Registra la información de la vivienda, del residente y del dispositivo de monitoreo.</p>
        <c:if test="${not empty requestScope.error}">
            <p class="estado alerta" role="alert"><c:out value="${requestScope.error}" /></p>
        </c:if>
        <form action="${pageContext.request.contextPath}/apartamentos" method="post">
            <h2>Información de la vivienda</h2>
            <div class="fila-formulario">
                <div class="campo-formulario"><label for="torre">Torre</label>
                    <input type="text" id="torre" name="torre" maxlength="10" required value="${requestScope.formulario.torre}"></div>
                <div class="campo-formulario"><label for="apartamento">Número de apartamento</label>
                    <input type="text" id="apartamento" name="apartamento" maxlength="10" required value="${requestScope.formulario.numero}"></div>
            </div>
            <div class="campo-formulario"><label for="residente">Nombre del residente</label>
                <input type="text" id="residente" name="residente" maxlength="100" required value="${requestScope.formulario.residente}"></div>
            <div class="campo-formulario"><label for="telefono">Teléfono de contacto</label>
                <input type="tel" id="telefono" name="telefono" maxlength="20" required value="${requestScope.formulario.telefono}"></div>
            <h2>Configuración del dispositivo</h2>
            <div class="campo-formulario"><label for="dispositivo">Código del dispositivo</label>
                <input type="text" id="dispositivo" name="dispositivo" maxlength="50" required value="${requestScope.formulario.codigoDispositivo}"></div>
            <div class="campo-formulario"><label for="tipo-dispositivo">Tipo de dispositivo</label>
                <select id="tipo-dispositivo" name="tipo-dispositivo" required>
                    <option value="">Seleccione una opción</option>
                    <option value="humo" ${requestScope.formulario.tipoDispositivo eq 'humo' ? 'selected' : ''}>Detector de humo</option>
                    <option value="humo-temperatura" ${requestScope.formulario.tipoDispositivo eq 'humo-temperatura' ? 'selected' : ''}>Detector de humo y temperatura</option>
                </select></div>
            <div class="campo-formulario"><label for="estado">Estado inicial</label>
                <select id="estado" name="estado" required>
                    <option value="">Seleccione una opción</option>
                    <option value="activo" ${requestScope.formulario.estado eq 'activo' ? 'selected' : ''}>Activo</option>
                    <option value="inactivo" ${requestScope.formulario.estado eq 'inactivo' ? 'selected' : ''}>Inactivo</option>
                </select></div>
            <div class="acciones-formulario"><button type="submit" class="boton">Registrar vivienda</button>
                <a href="${pageContext.request.contextPath}/apartamentos" class="boton boton-secundario">Cancelar</a></div>
        </form>
    </div>
</div></section></main>
<footer class="pie"><p>© 2026 FireControl - Sistema de monitoreo contra incendios</p></footer>
</body></html>
