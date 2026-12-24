package org.example.calculadoraspring.controller;

import org.example.calculadoraspring.dto.CalcularLetrasRequest;
import org.example.calculadoraspring.dto.CalcularLetrasResponse;
import org.example.calculadoraspring.service.CalculadoraLetrasService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CalcularLetrasControllerTest {

    private final CalculadoraLetrasService service = mock(CalculadoraLetrasService.class);
    private final CalcularLetrasController controller = new CalcularLetrasController(service);

    @Test
    void calcularDelegaParaServiceERetorna200() {
        CalcularLetrasRequest request = new CalcularLetrasRequest();
        request.setPalavra("Casa");
        request.setCifra("Sim");
        CalcularLetrasResponse response = new CalcularLetrasResponse(64224L);
        when(service.calcular(request)).thenReturn(response);

        ResponseEntity<CalcularLetrasResponse> result = controller.calcular(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(response, result.getBody());
        assertEquals(64224L, result.getBody().getResultado());
        verify(service).calcular(request);
    }
}