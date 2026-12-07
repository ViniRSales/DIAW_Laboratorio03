package br.pucminas.diaw.matriculas.model;

/**
 * Situacao de uma disciplina no processo de matricula.
 * - ABERTA: aceitando matriculas.
 * - LOTADA: atingiu o maximo de 60 inscritos; matriculas encerradas.
 * - ATIVA: apos o periodo, tinha pelo menos 3 inscritos e ocorrera no semestre.
 * - CANCELADA: apos o periodo, nao atingiu o minimo de 3 inscritos.
 */
public enum StatusDisciplina {
    ABERTA,
    LOTADA,
    ATIVA,
    CANCELADA
}
