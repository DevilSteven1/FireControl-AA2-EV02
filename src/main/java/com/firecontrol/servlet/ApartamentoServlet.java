package com.firecontrol.servlet;

import com.firecontrol.dao.ApartamentoDAO;
import com.firecontrol.model.Apartamento;
import com.firecontrol.validation.ApartamentoValidator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/apartamentos")
public class ApartamentoServlet extends HttpServlet {
    private final ApartamentoDAO dao = new ApartamentoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        try {
            var apartamentos = dao.listar();
            request.setAttribute("apartamentos", apartamentos);
            request.setAttribute("totalApartamentos", apartamentos.size());
            request.setAttribute("totalDispositivos", apartamentos.stream()
                    .filter(a -> "activo".equalsIgnoreCase(a.getEstadoDispositivo())).count());
            request.setAttribute("totalAlertas", apartamentos.stream()
                    .filter(a -> "alerta".equalsIgnoreCase(a.getEstadoDispositivo())).count());
            request.setAttribute("registroExitoso", "1".equals(request.getParameter("registro")));
            request.getRequestDispatcher("/WEB-INF/views/monitoreo.jsp").forward(request, response);
        } catch (SQLException ex) {
            getServletContext().log("Error consultando apartamentos", ex);
            response.sendError(HttpServletResponse.SC_SERVICE_UNAVAILABLE,
                    "No fue posible consultar la base de datos. Verifique la configuración de MariaDB.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Apartamento apartamento = new Apartamento(
                request.getParameter("torre"),
                request.getParameter("apartamento"),
                request.getParameter("residente"),
                request.getParameter("telefono"),
                request.getParameter("dispositivo"),
                request.getParameter("tipo-dispositivo"),
                request.getParameter("estado"));

        String error = ApartamentoValidator.validar(apartamento);
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("formulario", apartamento);
            request.getRequestDispatcher("/WEB-INF/views/formulario-vivienda.jsp").forward(request, response);
            return;
        }

        try {
            dao.registrar(apartamento);
            response.sendRedirect(request.getContextPath() + "/apartamentos?registro=1");
        } catch (SQLException ex) {
            getServletContext().log("Error registrando apartamento", ex);
            String message = ex.getErrorCode() == 1062
                    ? "El número de apartamento o el código del dispositivo ya se encuentra registrado."
                    : "No fue posible guardar el registro. Verifique la conexión y la estructura de la base de datos.";
            request.setAttribute("error", message);
            request.setAttribute("formulario", apartamento);
            request.getRequestDispatcher("/WEB-INF/views/formulario-vivienda.jsp").forward(request, response);
        }
    }
}
