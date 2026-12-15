package com.firecontrol.validation;

import com.firecontrol.model.Apartamento;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApartamentoValidatorTest {
    @Test
    void aceptaRegistroCompleto() {
        Apartamento a = new Apartamento("2", "302", "Carlos Rodríguez", "3001234567", "FC-302",
                "humo-temperatura", "activo");
        assertNull(ApartamentoValidator.validar(a));
    }

    @Test
    void rechazaCamposObligatoriosVacios() {
        Apartamento a = new Apartamento("", "302", "Carlos Rodríguez", "3001234567", "FC-302",
                "humo", "activo");
        assertEquals("Todos los campos son obligatorios.", ApartamentoValidator.validar(a));
    }

    @Test
    void rechazaTelefonoConLetras() {
        Apartamento a = new Apartamento("2", "302", "Carlos Rodríguez", "teléfonoABC", "FC-302",
                "humo", "activo");
        assertEquals("El teléfono contiene caracteres no válidos.", ApartamentoValidator.validar(a));
    }

    @Test
    void rechazaTipoDeDispositivoNoPermitido() {
        Apartamento a = new Apartamento("2", "302", "Carlos Rodríguez", "3001234567", "FC-302",
                "camara", "activo");
        assertEquals("Seleccione un tipo de dispositivo válido.", ApartamentoValidator.validar(a));
    }
}
