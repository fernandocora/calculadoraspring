package org.example.calculadoraspring.controller;

import org.example.calculadoraspring.dto.CalcularLetrasRequest;
import org.example.calculadoraspring.dto.CalcularLetrasResponse;
import org.example.calculadoraspring.service.CalculadoraLetrasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/calcular-letras")
public class CalcularLetrasController {
    private final CalculadoraLetrasService calculadoraLetrasService;

    public CalcularLetrasController(CalculadoraLetrasService calculadoraLetrasService) {
        this.calculadoraLetrasService = calculadoraLetrasService;
    }

    @PostMapping
    public ResponseEntity<CalcularLetrasResponse> calcular(@Valid @RequestBody CalcularLetrasRequest calcularLetrasRequest) {
        return ResponseEntity.ok(calculadoraLetrasService.calcular(calcularLetrasRequest));
    }
}
