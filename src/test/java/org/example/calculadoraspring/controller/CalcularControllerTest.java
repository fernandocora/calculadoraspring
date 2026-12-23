package org.example.calculadoraspring.controller;

import org.example.calculadoraspring.dto.CalcularRequest;
import org.example.calculadoraspring.dto.CalcularResponse;
import org.example.calculadoraspring.service.CalculadoraService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CalcularControllerTest {

    private final CalculadoraService service = mock(CalculadoraService.class);
    private final CalcularController controller = new CalcularController(service);

    @Test
    void calcularDelegaParaServiceERetorna200() {
        CalcularRequest request = new CalcularRequest();
        request.setValor1(new BigDecimal("10"));
        request.setValor2(new BigDecimal("5"));
        request.setOpt(1);

        CalcularResponse response =
                new CalcularResponse("SOMA", new BigDecimal("10"), new BigDecimal("5"), new BigDecimal("15"), "Resultado da soma: 10 + 5 = 15.");
        when(service.calcular(request)).thenReturn(response);

        ResponseEntity<CalcularResponse> result = controller.calcular(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(response, result.getBody());
        verify(service).calcular(request);
    }
}
