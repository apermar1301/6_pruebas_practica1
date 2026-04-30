package dam2526.pruebas.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import dam2526.pruebas.EvaluadorNotas;

public class EvaluadorNotasTest {

    // CP-01: Nota negativa → Excepción
    @Test
    void notaNegativa_lanzaExcepcion() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        assertThrows(IllegalArgumentException.class, () -> evaluador.clasificarNota(-1));
    }

    // CP-02: Nota mínima válida (0) → Suspenso
    @Test
    void notaCero_devuelveSuspenso() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(0);
        assertEquals("Suspenso", resultado);
    }

    // CP-03: Último suspenso (4) → Suspenso
    @Test
    void notaCuatro_devuelveSuspenso() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(4);
        assertEquals("Suspenso", resultado);
    }

    // CP-04: Primer aprobado (5) → Aprobado
    @Test
    void notaCinco_devuelveAprobado() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(5);
        assertEquals("Aprobado", resultado);
    }

    // CP-05: Último aprobado (6) → Aprobado
    @Test
    void notaSeis_devuelveAprobado() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(6);
        assertEquals("Aprobado", resultado);
    }

    // CP-06: Primer notable (7) → Notable
    @Test
    void notaSiete_devuelveNotable() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(7);
        assertEquals("Notable", resultado);
    }

    // CP-07: Último notable (8) → Notable
    @Test
    void notaOcho_devuelveNotable() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(8);
        assertEquals("Notable", resultado);
    }

    // CP-08: Primer sobresaliente (9) → Sobresaliente
    @Test
    void notaNueve_devuelveSobresaliente() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(9);
        assertEquals("Sobresaliente", resultado);
    }

    // CP-09: Nota máxima válida (10) → Sobresaliente
    @Test
    void notaDiez_devuelveSobresaliente() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        String resultado = evaluador.clasificarNota(10);
        assertEquals("Sobresaliente", resultado);
    }

    // CP-10: Nota superior al máximo (11) → Excepción
    @Test
    void notaMayorQueDiez_lanzaExcepcion() {
        EvaluadorNotas evaluador = new EvaluadorNotas();
        assertThrows(IllegalArgumentException.class, () -> evaluador.clasificarNota(11));
    }
}
