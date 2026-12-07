package br.pucminas.diaw.matriculas.exception;

/** Lancada quando uma regra de negocio e violada (ex.: limite de disciplinas). */
public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
