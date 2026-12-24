package org.example.calculadoraspring.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Data
public class CalcularLetrasRequest {
    @NotBlank(message = "O campo palavra é obrigatório.")
    @Size(max = 6, message = "A palavra deve ter no máximo 6 caracteres.")
    @Pattern(regexp = "^[A-Za-z]+$", message = "A palavra deve conter apenas letras de A a Z, sem acentos, espaços ou números.")
    private String palavra;

    @Pattern(regexp = "Sim|Não", message = "cifra deve ser Sim ou Não")
    private String cifra = "Não";
}
