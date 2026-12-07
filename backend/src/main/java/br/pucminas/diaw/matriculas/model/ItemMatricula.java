package br.pucminas.diaw.matriculas.model;

/**
 * Item de uma matricula: associa uma disciplina ao seu tipo de inscricao
 * (obrigatoria ou optativa). Documento embutido dentro de {@link Matricula}.
 */
public class ItemMatricula {

    private String disciplinaId;

    private TipoInscricao tipo;

    public ItemMatricula() {
    }

    public ItemMatricula(String disciplinaId, TipoInscricao tipo) {
        this.disciplinaId = disciplinaId;
        this.tipo = tipo;
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    public void setDisciplinaId(String disciplinaId) {
        this.disciplinaId = disciplinaId;
    }

    public TipoInscricao getTipo() {
        return tipo;
    }

    public void setTipo(TipoInscricao tipo) {
        this.tipo = tipo;
    }
}
