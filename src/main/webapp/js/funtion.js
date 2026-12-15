// login.html

const formularioLogin = document.querySelector("#login-form");

if (formularioLogin) {
    formularioLogin.addEventListener("submit", function (evento) {
        evento.preventDefault();

        const correo = document.querySelector("#usuario").value.trim();
        const contrasena = document.querySelector("#contraseña").value;
        const mensaje = document.querySelector("#mensaje-login");

        if (correo === "" || contrasena.trim() === "") {
            mensaje.textContent = "Debes completar ambos campos.";
            return;
        }

        mensaje.textContent = "Acceso de demostración correcto. Bienvenido a FireControl.";

        window.location.href = "monitoreo.html";
    });
}

// Monitoreo

const buscadorVivienda = document.querySelector("#buscar-vivienda");
const filtroEstado = document.querySelector("#filtro-estado");

if (buscadorVivienda && filtroEstado) {

    // Cargar las viviendas registradas desde el formulario.
    const cuerpoTabla = document.querySelector(".lista-viviendas tbody");

    let viviendasGuardadas = [];

    try {
        viviendasGuardadas = JSON.parse(
            localStorage.getItem("firecontrolViviendas") || "[]"
        );

        if (!Array.isArray(viviendasGuardadas)) {
            viviendasGuardadas = [];
        }
    } catch {
        viviendasGuardadas = [];
    }

    viviendasGuardadas.forEach(vivienda => {
        const fila = document.createElement("tr");

        const datos = [
            `${vivienda.torre} - ${vivienda.apartamento}`,
            vivienda.residente,
            vivienda.estado === "activo" ? "Conectado" : "Desconectado"
        ];

        datos.forEach(dato => {
            const celda = document.createElement("td");
            celda.textContent = dato;
            fila.appendChild(celda);
        });

        const celdaEstado = document.createElement("td");
        const indicador = document.createElement("span");

        indicador.classList.add(
            "estado",
            vivienda.estado === "activo" ? "activo" : "inactivo"
        );

        indicador.textContent =
            vivienda.estado === "activo" ? "Activo" : "Inactivo";

        celdaEstado.appendChild(indicador);
        fila.appendChild(celdaEstado);

        const celdaAccion = document.createElement("td");
        const enlace = document.createElement("a");

        enlace.href = "vivienda.html";
        enlace.className = "enlace-accion";
        enlace.textContent = "Ver detalle";

        celdaAccion.appendChild(enlace);
        fila.appendChild(celdaAccion);

        cuerpoTabla.appendChild(fila);
    });

    const tablaViviendas = document.querySelector(
        ".lista-viviendas tbody"
    );

    const filasViviendas = Array.from(
        tablaViviendas.querySelectorAll("tr")
    );

    const totalViviendas = document.querySelector("#total-viviendas");
    const totalDispositivos = document.querySelector("#total-dispositivos");
    const totalAlertas = document.querySelector("#total-alertas");
    const mensajeViviendas = document.querySelector("#mensaje-viviendas");

    // Actualizar los contadores con los registros de la tabla.
    function actualizarResumen() {
        totalViviendas.textContent = filasViviendas.length;

        const dispositivosConectados = filasViviendas.filter(fila =>
            fila.cells[2].textContent.trim().toLowerCase() === "conectado"
        ).length;

        const alertasActivas = filasViviendas.filter(fila =>
            fila.querySelector(".estado.alerta")
        ).length;

        totalDispositivos.textContent = dispositivosConectados;
        totalAlertas.textContent = alertasActivas;
    }

    // Buscar viviendas y filtrar por estado.
    function filtrarViviendas() {
        const busqueda = buscadorVivienda.value.trim().toLowerCase();
        const estadoSeleccionado = filtroEstado.value;
        let viviendasVisibles = 0;

        filasViviendas.forEach(fila => {
            const informacion = fila.textContent.toLowerCase();

            const coincideBusqueda = informacion.includes(busqueda);

            const estado = fila.querySelector(".estado");

            const coincideEstado =
                estadoSeleccionado === "todos" ||
                estado.classList.contains(estadoSeleccionado);

            const mostrar = coincideBusqueda && coincideEstado;

            fila.hidden = !mostrar;

            if (mostrar) {
                viviendasVisibles++;
            }
        });

        mensajeViviendas.textContent = viviendasVisibles === 0
            ? "No se encontraron viviendas con esos criterios."
            : `Viviendas encontradas: ${viviendasVisibles}`;
    }

    // Escuchar los cambios del buscador y del filtro.
    buscadorVivienda.addEventListener("input", filtrarViviendas);
    filtroEstado.addEventListener("change", filtrarViviendas);

    // Inicializar el módulo.
    actualizarResumen();
    filtrarViviendas();
}

// REPORTES
  

const formularioReportes = document.querySelector("#formulario-reportes");

if (formularioReportes) {
    const fechaInicial = document.querySelector("#fecha-inicial");
    const fechaFinal = document.querySelector("#fecha-final");
    const tipoEvento = document.querySelector("#tipo-evento");
    const tablaReportes = document.querySelector(".tabla-reportes tbody");
    const mensajeReportes = document.querySelector("#mensaje-reportes");

    const filasReportes = Array.from(tablaReportes.querySelectorAll("tr"));

    function convertirFecha(texto) {
        const [fecha, hora] = texto.trim().split(" ");
        const [dia, mes, anio] = fecha.split("/").map(Number);

        return {
            fecha: `${anio}-${String(mes).padStart(2, "0")}-${String(dia).padStart(2, "0")}`,
            hora
        };
    }

    function consultarReportes(evento) {
        evento.preventDefault();

        const inicio = fechaInicial.value;
        const final = fechaFinal.value;
        const tipo = tipoEvento.value.toLowerCase();

        if (inicio && final && inicio > final) {
            mensajeReportes.textContent =
                "La fecha inicial no puede ser posterior a la fecha final.";
            return;
        }

        let encontrados = 0;

        filasReportes.forEach(fila => {
            const fechaEvento = convertirFecha(fila.cells[0].textContent);
            const eventoTabla = fila.cells[2].textContent
                .trim()
                .toLowerCase();

            const coincideInicio =
                !inicio || fechaEvento.fecha >= inicio;

            const coincideFinal =
                !final || fechaEvento.fecha <= final;

            const coincideTipo =
                !tipo || eventoTabla === tipo;

            const mostrar =
                coincideInicio && coincideFinal && coincideTipo;

            fila.hidden = !mostrar;

            if (mostrar) {
                encontrados++;
            }
        });

        mensajeReportes.textContent =
            `Se encontraron ${encontrados} eventos.`;
    }

    formularioReportes.addEventListener("submit", consultarReportes);

    formularioReportes.addEventListener("reset", () => {
        filasReportes.forEach(fila => {
            fila.hidden = false;
        });

        mensajeReportes.textContent =
            `Se muestran todos los eventos: ${filasReportes.length}.`;
    });

    const totalEventos = document.querySelector("#total-eventos");
    const totalAlertas = document.querySelector("#total-alerta-reporte");
    const totalNormales = document.querySelector("#total-normales");

    const alertas = filasReportes.filter(fila =>
        fila.querySelector(".estado.alerta")
    ).length;

    if (totalEventos) totalEventos.textContent = filasReportes.length;
    if (totalAlertas) totalAlertas.textContent = alertas;
    if (totalNormales) totalNormales.textContent = filasReportes.length - alertas;

    mensajeReportes.textContent =
        `Se muestran todos los eventos: ${filasReportes.length}.`;
}


// VIVIENDA

const estadoAlarma = document.querySelector("#estado-alarma");
const botonActivar = document.querySelector("#activar-alarma");
const botonDesactivar = document.querySelector("#desactivar-alarma");

if (estadoAlarma && botonActivar && botonDesactivar) {
    const mensajeAlarma = document.querySelector("#mensaje-alarma");
    const historialVivienda = document.querySelector("#historial-vivienda");

    function registrarEvento(descripcion, estado) {
        const ahora = new Date();

        const fecha = ahora.toLocaleDateString("es-CO");
        const hora = ahora.toLocaleTimeString("es-CO", {
            hour: "2-digit",
            minute: "2-digit",
            hour12: false
        });

        const fila = document.createElement("tr");

        const celdaFecha = document.createElement("td");
        celdaFecha.textContent = `${fecha} ${hora}`;

        const celdaEvento = document.createElement("td");
        celdaEvento.textContent = descripcion;

        const celdaEstado = document.createElement("td");
        celdaEstado.textContent = estado;

        fila.append(celdaFecha, celdaEvento, celdaEstado);
        historialVivienda.prepend(fila);
    }

    function cambiarEstadoAlarma(activar) {
        const yaEstaActiva = estadoAlarma.classList.contains("activo");

        if (activar === yaEstaActiva) {
            mensajeAlarma.textContent = activar
                ? "La alarma ya está activa."
                : "La alarma ya está desactivada.";
            return;
        }

        estadoAlarma.classList.toggle("activo", activar);
        estadoAlarma.classList.toggle("inactivo", !activar);

        estadoAlarma.textContent = activar
            ? "Alarma activa"
            : "Alarma desactivada";

        mensajeAlarma.textContent = activar
            ? "Alarma activada en modo de demostración."
            : "Alarma desactivada en modo de demostración.";

        registrarEvento(
            activar ? "Activación de alarma" : "Desactivación de alarma",
            activar ? "Activa" : "Desactivada"
        );
    }

    botonActivar.addEventListener("click", () => {
        cambiarEstadoAlarma(true);
    });

    botonDesactivar.addEventListener("click", () => {
        cambiarEstadoAlarma(false);
    });
}


// FORMULARIO DE VIVIENDA
 

const formularioVivienda = document.querySelector("#formulario-vivienda");

if (formularioVivienda) {
    formularioVivienda.addEventListener("submit", function (evento) {
        evento.preventDefault();

        const nuevaVivienda = {
            torre: document.querySelector("#torre").value.trim(),
            apartamento: document.querySelector("#apartamento").value.trim(),
            residente: document.querySelector("#residente").value.trim(),
            telefono: document.querySelector("#telefono").value.trim(),
            dispositivo: document.querySelector("#dispositivo").value.trim(),
            tipoDispositivo: document.querySelector("#tipo-dispositivo").value,
            estado: document.querySelector("#estado").value
        };

        const mensaje = document.querySelector("#mensaje-registro");

        if (Object.values(nuevaVivienda).some(valor => !valor)) {
            mensaje.textContent = "Completa todos los campos.";
            return;
        }

        let viviendasGuardadas = [];

        try {
            viviendasGuardadas = JSON.parse(
                localStorage.getItem("firecontrolViviendas") || "[]"
            );

            if (!Array.isArray(viviendasGuardadas)) {
                viviendasGuardadas = [];
            }
        } catch {
            mensaje.textContent = "No se pudieron leer los registros guardados.";
            return;
        }

        const existe = viviendasGuardadas.some(vivienda =>
            vivienda.torre.toLowerCase() === nuevaVivienda.torre.toLowerCase() &&
            vivienda.apartamento.toLowerCase() === nuevaVivienda.apartamento.toLowerCase()
        );

        if (existe) {
            mensaje.textContent =
                "Esa vivienda ya está registrada. Verifica la torre y el número.";
            return;
        }

        viviendasGuardadas.push(nuevaVivienda);

        try {
            localStorage.setItem(
                "firecontrolViviendas",
                JSON.stringify(viviendasGuardadas)
            );
        } catch {
            mensaje.textContent =
                "No se pudo guardar el registro en este navegador.";
            return;
        }

        mensaje.textContent = "Vivienda registrada correctamente.";

        window.location.href = "monitoreo.html";
    });
}

