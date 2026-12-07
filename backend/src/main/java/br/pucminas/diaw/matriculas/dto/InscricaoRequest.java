package br.pucminas.diaw.matriculas.dto;

import br.pucminas.diaw.matriculas.model.TipoInscricao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Pedido de inscricao de um aluno em uma disciplina no semestre corrente. */
public record InscricaoRequest(
        @NotBlank String disciplinaId,
        @NotNull TipoInscricao tipo
) {
}
