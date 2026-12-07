package br.pucminas.diaw.matriculas.dto;

import br.pucminas.diaw.matriculas.model.TipoUsuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Dados para cadastro de um novo usuario (feito pela secretaria). */
public record RegistroUsuarioRequest(
        @NotBlank String nome,
        @NotBlank String username,
        @NotBlank @Size(min = 6, message = "A senha deve ter ao menos 6 caracteres") String senha,
        @NotNull TipoUsuario tipo,
        String matricula,
        String departamento
) {
}
