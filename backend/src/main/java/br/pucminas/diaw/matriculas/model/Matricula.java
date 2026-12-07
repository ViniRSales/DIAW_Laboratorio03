package br.pucminas.diaw.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Matricula de um aluno em um semestre. Reune ate 4 disciplinas obrigatorias
 * (1a opcao) e ate 2 optativas (alternativas), conforme a especificacao.
 */
@Document(collection = "matriculas")
public class Matricula {

    public static final int MAX_OBRIGATORIAS = 4;
    public static final int MAX_OPTATIVAS = 2;

    @Id
    private String id;

    private String alunoId;

    private String semestre;

    private List<ItemMatricula> itens = new ArrayList<>();

    private Instant criadaEm = Instant.now();

    public Matricula() {
    }

    public Matricula(String alunoId, String semestre) {
        this.alunoId = alunoId;
        this.semestre = semestre;
    }

    public long contar(TipoInscricao tipo) {
        return itens.stream().filter(i -> i.getTipo() == tipo).count();
    }

    public boolean contemDisciplina(String disciplinaId) {
        return itens.stream().anyMatch(i -> i.getDisciplinaId().equals(disciplinaId));
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(String alunoId) {
        this.alunoId = alunoId;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public List<ItemMatricula> getItens() {
        return itens;
    }

    public void setItens(List<ItemMatricula> itens) {
        this.itens = itens;
    }

    public Instant getCriadaEm() {
        return criadaEm;
    }

    public void setCriadaEm(Instant criadaEm) {
        this.criadaEm = criadaEm;
    }
}
