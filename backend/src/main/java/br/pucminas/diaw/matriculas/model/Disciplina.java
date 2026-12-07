package br.pucminas.diaw.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Disciplina oferecida em um semestre.
 *
 * Regras de negocio associadas:
 * - Minimo de 3 inscritos para que a disciplina fique ATIVA ao final do periodo.
 * - Maximo de 60 inscritos; ao atingir esse numero a disciplina fica LOTADA.
 */
@Document(collection = "disciplinas")
public class Disciplina {

    public static final int MIN_INSCRITOS = 3;
    public static final int MAX_INSCRITOS = 60;

    @Id
    private String id;

    private String codigo;

    private String nome;

    private int creditos;

    /** Id do professor responsavel pela disciplina. */
    private String professorId;

    /** Id do curso ao qual a disciplina pertence. */
    private String cursoId;

    /** Numero atual de alunos matriculados. */
    private int inscritos;

    private StatusDisciplina status = StatusDisciplina.ABERTA;

    public Disciplina() {
    }

    public Disciplina(String codigo, String nome, int creditos, String cursoId) {
        this.codigo = codigo;
        this.nome = nome;
        this.creditos = creditos;
        this.cursoId = cursoId;
    }

    /** Indica se a disciplina ainda pode receber novas matriculas. */
    public boolean podeInscrever() {
        return status == StatusDisciplina.ABERTA && inscritos < MAX_INSCRITOS;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public String getProfessorId() {
        return professorId;
    }

    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }

    public String getCursoId() {
        return cursoId;
    }

    public void setCursoId(String cursoId) {
        this.cursoId = cursoId;
    }

    public int getInscritos() {
        return inscritos;
    }

    public void setInscritos(int inscritos) {
        this.inscritos = inscritos;
    }

    public StatusDisciplina getStatus() {
        return status;
    }

    public void setStatus(StatusDisciplina status) {
        this.status = status;
    }
}
