package br.pucminas.diaw.matriculas.service;

import br.pucminas.diaw.matriculas.model.Cobranca;
import br.pucminas.diaw.matriculas.model.Disciplina;
import br.pucminas.diaw.matriculas.model.ItemMatricula;
import br.pucminas.diaw.matriculas.model.Matricula;
import br.pucminas.diaw.matriculas.repository.CobrancaRepository;
import br.pucminas.diaw.matriculas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Sistema de cobrancas. E notificado pelo sistema de matriculas quando um aluno
 * se inscreve em um semestre, gerando uma cobranca proporcional aos creditos
 * das disciplinas escolhidas.
 */
@Service
public class CobrancaService {

    /** Valor cobrado por credito de disciplina (exemplo didatico). */
    private static final double VALOR_POR_CREDITO = 150.0;

    private final CobrancaRepository cobrancaRepository;
    private final DisciplinaRepository disciplinaRepository;

    public CobrancaService(CobrancaRepository cobrancaRepository,
                           DisciplinaRepository disciplinaRepository) {
        this.cobrancaRepository = cobrancaRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    /**
     * Gera (ou regenera) a cobranca de uma matricula. Chamado pelo
     * MatriculaService como a notificacao prevista na especificacao.
     */
    public Cobranca gerarParaMatricula(Matricula matricula) {
        double valor = calcularValor(matricula);

        Cobranca cobranca = cobrancaRepository.findByAlunoId(matricula.getAlunoId()).stream()
                .filter(c -> matricula.getId().equals(c.getMatriculaId()))
                .findFirst()
                .orElse(new Cobranca(matricula.getAlunoId(), matricula.getId(),
                        matricula.getSemestre(), valor));

        cobranca.setValor(valor);
        return cobrancaRepository.save(cobranca);
    }

    private double calcularValor(Matricula matricula) {
        double total = 0.0;
        for (ItemMatricula item : matricula.getItens()) {
            Disciplina d = disciplinaRepository.findById(item.getDisciplinaId()).orElse(null);
            if (d != null) {
                total += d.getCreditos() * VALOR_POR_CREDITO;
            }
        }
        return total;
    }

    public List<Cobranca> listarPorAluno(String alunoId) {
        return cobrancaRepository.findByAlunoId(alunoId);
    }
}
