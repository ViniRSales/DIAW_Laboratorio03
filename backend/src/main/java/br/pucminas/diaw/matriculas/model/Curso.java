package br.pucminas.diaw.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Curso oferecido pela universidade. Cada curso possui um nome, um numero de
 * creditos e e constituido por diversas disciplinas (referenciadas por id).
 */
@Document(collection = "cursos")
public class Curso {

    @Id
    private String id;

    private String nome;

    private int creditos;

    /** Ids das disciplinas que compoem o curso. */
    private List<String> disciplinaIds = new ArrayList<>();

    public Curso() {
    }

    public Curso(String nome, int creditos) {
        this.nome = nome;
        this.creditos = creditos;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<String> getDisciplinaIds() {
        return disciplinaIds;
    }

    public void setDisciplinaIds(List<String> disciplinaIds) {
        this.disciplinaIds = disciplinaIds;
    }
}
