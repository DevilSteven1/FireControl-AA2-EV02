package com.firecontrol.validation;

import com.firecontrol.model.Apartamento;

import java.util.Set;

public final class ApartamentoValidator {
    private static final Set<String> TIPOS = Set.of("humo", "humo-temperatura");
    private static final Set<String> ESTADOS = Set.of("activo", "inactivo");
    private ApartamentoValidator() { }

    public static String validar(Apartamento a) {
        if (a == null) return "No se recibieron datos del formulario.";
        if (vacio(a.getTorre()) || vacio(a.getNumero()) || vacio(a.getResidente()) ||
            vacio(a.getTelefono()) || vacio(a.getCodigoDispositivo()) ||
            vacio(a.getTipoDispositivo()) || vacio(a.getEstado())) {
            return "Todos los campos son obligatorios.";
        }
        if (a.getTorre().length() > 10 || a.getNumero().length() > 10) {
            return "La torre y el número de apartamento admiten máximo 10 caracteres.";
        }
        if (a.getResidente().length() > 100 || a.getTelefono().length() > 20) {
            return "El nombre del residente o el teléfono supera la longitud permitida.";
        }
        if (!a.getTelefono().matches("[0-9+() -]{7,20}")) {
            return "El teléfono contiene caracteres no válidos.";
        }
        if (a.getCodigoDispositivo().length() > 50) {
            return "El código del dispositivo admite máximo 50 caracteres.";
        }
        if (!TIPOS.contains(a.getTipoDispositivo())) return "Seleccione un tipo de dispositivo válido.";
        if (!ESTADOS.contains(a.getEstado())) return "Seleccione un estado válido.";
        return null;
    }

    private static boolean vacio(String value) { return value == null || value.trim().isEmpty(); }
}
