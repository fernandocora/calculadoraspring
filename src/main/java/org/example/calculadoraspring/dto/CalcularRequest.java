package org.example.calculadoraspring.dto;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class CalcularRequest {

    @NotNull(message = "O campo valor1 é obrigatório.")
    private BigDecimal valor1;

    @NotNull(message = "O campo valor2 é obrigatório.")
    private BigDecimal valor2;

    private BigDecimal valor3;

    @NotNull(message = "O campo opt é obrigatório.")
    @Min(value = 0, message = "O campo opt deve estar entre 0 e 4.")
    @Max(value = 4, message = "O campo opt deve estar entre 0 e 4.")
    private Integer opt;

    @Min(0)
    @Max(10)
    private Integer decimais;

}
