package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.CalcularLetrasRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraLetrasServiceTest {

    private final CalculadoraLetrasService service = new CalculadoraLetrasService();

    private long calcular(String palavra, String cifra) {
        CalcularLetrasRequest request = new CalcularLetrasRequest();
        request.setPalavra(palavra);
        request.setCifra(cifra);
        return service.calcular(request).getResultado();
    }

    @Test
    void convertePalavraSemCifra() {
        assertEquals(31191L, calcular("Casa", "Não"));
    }

    @Test
    void cifraNulaNaoDesloca() {
        assertEquals(31191L, calcular("Casa", null));
    }

    @Test
    void ignoraDiferencaEntreMaiusculasEMinusculas() {
        assertEquals(calcular("CASA", null), calcular("casa", null));
    }

    @Test
    void converteUmaLetra() {
        assertEquals(1L, calcular("A", null));
        assertEquals(26L, calcular("z", null));
    }

    @Test
    void suportaMaiorResultadoSemCifra() {
        assertEquals(262626262626L, calcular("ZZZZZZ", null));
    }

    @Test
    void cifraDesloca3PosicoesParaADireita() {
        assertEquals(64224L, calcular("Casa", "Sim"));
    }

    @Test
    void cifraDaVoltaNoFimDoAlfabeto() {
        assertEquals(123L, calcular("XYZ", "Sim"));
        assertEquals(333333L, calcular("ZZZZZZ", "Sim"));
    }

    @Test
    void cifraSuportaMaiorResultadoPossivel() {
        assertEquals(262626262626L, calcular("WWWWWW", "Sim"));
    }
}