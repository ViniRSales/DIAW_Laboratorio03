package br.pucminas.diaw.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

/**
 * Cobranca gerada pelo sistema de cobrancas apos o aluno se inscrever em um
 * semestre. O sistema de matriculas notifica o sistema de cobrancas, que
 * registra o valor a ser cobrado do aluno pelas disciplinas do semestre.
 */
@Document(collection = "cobrancas")
public class Cobranca {

    @Id
    private String id;

    private String alunoId;

    private String matriculaId;

    private String semestre;

    private double valor;

    private StatusCobranca status = StatusCobranca.PENDENTE;

    private Instant geradaEm = Instant.now();

    public Cobranca() {
    }

    public Cobranca(String alunoId, String matriculaId, String semestre, double valor) {
        this.alunoId = alunoId;
        this.matriculaId = matriculaId;
        this.semestre = semestre;
        this.valor = valor;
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

    public String getMatriculaId() {
        return matriculaId;
    }

    public void setMatriculaId(String matriculaId) {
        this.matriculaId = matriculaId;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public StatusCobranca getStatus() {
        return status;
    }

    public void setStatus(StatusCobranca status) {
        this.status = status;
    }

    public Instant getGeradaEm() {
        return geradaEm;
    }

    public void setGeradaEm(Instant geradaEm) {
        this.geradaEm = geradaEm;
    }
}
