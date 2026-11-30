package org.example.calculadoraspring.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
public class AutenticarRequest {

    @NotBlank(message = "O campo usuario é obrigatório.")
    private String usuario;

    @NotBlank(message = "O campo senha é obrigatório.")
    private String senha;

    @Pattern(regexp = "Sim|Não", message = "lembrar deve ser Sim ou Não")
    private String lembrar;

}
