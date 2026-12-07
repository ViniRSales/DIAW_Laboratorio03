package br.pucminas.diaw.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

/** Credenciais enviadas no login. */
public record LoginRequest(
        @NotBlank String username,
        @NotBlank String senha
) {
}
