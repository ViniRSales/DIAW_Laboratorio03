package br.pucminas.diaw.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

/**
 * Janela de tempo durante a qual os alunos podem efetuar ou cancelar matriculas.
 * Apenas um periodo deve estar aberto por vez.
 */
@Document(collection = "periodos")
public class PeriodoMatricula {

    @Id
    private String id;

    /** Identificacao do semestre, ex.: "2026/1". */
    private String semestre;

    private LocalDate dataInicio;

    private LocalDate dataFim;

    private boolean aberto;

    public PeriodoMatricula() {
    }

    public PeriodoMatricula(String semestre, LocalDate dataInicio, LocalDate dataFim) {
        this.semestre = semestre;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.aberto = true;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public boolean isAberto() {
        return aberto;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }
}
