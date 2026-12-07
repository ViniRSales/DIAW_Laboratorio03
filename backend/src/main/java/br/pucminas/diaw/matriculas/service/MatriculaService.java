package br.pucminas.diaw.matriculas.service;

import br.pucminas.diaw.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.diaw.matriculas.exception.RegraNegocioException;
import br.pucminas.diaw.matriculas.model.Disciplina;
import br.pucminas.diaw.matriculas.model.ItemMatricula;
import br.pucminas.diaw.matriculas.model.Matricula;
import br.pucminas.diaw.matriculas.model.PeriodoMatricula;
import br.pucminas.diaw.matriculas.model.StatusDisciplina;
import br.pucminas.diaw.matriculas.model.TipoInscricao;
import br.pucminas.diaw.matriculas.repository.DisciplinaRepository;
import br.pucminas.diaw.matriculas.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Nucleo do sistema de matriculas. Concentra as regras:
 * - matriculas e cancelamentos so dentro de um periodo aberto;
 * - ate 4 disciplinas obrigatorias e ate 2 optativas por aluno;
 * - maximo de 60 inscritos por disciplina (encerra ao atingir);
 * - notifica o sistema de cobrancas apos cada alteracao.
 */
@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final PeriodoMatriculaService periodoService;
    private final CobrancaService cobrancaService;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            DisciplinaRepository disciplinaRepository,
                            PeriodoMatriculaService periodoService,
                            CobrancaService cobrancaService) {
        this.matriculaRepository = matriculaRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.periodoService = periodoService;
        this.cobrancaService = cobrancaService;
    }

    /** Matricula um aluno em uma disciplina dentro do periodo corrente. */
    public Matricula inscrever(String alunoId, String disciplinaId, TipoInscricao tipo) {
        PeriodoMatricula periodo = periodoService.exigirPeriodoAberto();

        Disciplina disciplina = disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina nao encontrada: " + disciplinaId));

        if (!disciplina.podeInscrever()) {
            throw new RegraNegocioException(
                    "A disciplina '" + disciplina.getNome() + "' nao esta aceitando matriculas (status "
                            + disciplina.getStatus() + ", " + disciplina.getInscritos() + " inscritos).");
        }

        Matricula matricula = matriculaRepository
                .findByAlunoIdAndSemestre(alunoId, periodo.getSemestre())
                .orElseGet(() -> new Matricula(alunoId, periodo.getSemestre()));

        if (matricula.contemDisciplina(disciplinaId)) {
            throw new RegraNegocioException("O aluno ja esta matriculado nesta disciplina.");
        }

        if (tipo == TipoInscricao.OBRIGATORIA
                && matricula.contar(TipoInscricao.OBRIGATORIA) >= Matricula.MAX_OBRIGATORIAS) {
            throw new RegraNegocioException(
                    "Limite de " + Matricula.MAX_OBRIGATORIAS + " disciplinas obrigatorias atingido.");
        }
        if (tipo == TipoInscricao.OPTATIVA
                && matricula.contar(TipoInscricao.OPTATIVA) >= Matricula.MAX_OPTATIVAS) {
            throw new RegraNegocioException(
                    "Limite de " + Matricula.MAX_OPTATIVAS + " disciplinas optativas atingido.");
        }

        matricula.getItens().add(new ItemMatricula(disciplinaId, tipo));
        matricula = matriculaRepository.save(matricula);

        // Atualiza contagem e, se chegou ao maximo, encerra as inscricoes.
        disciplina.setInscritos(disciplina.getInscritos() + 1);
        if (disciplina.getInscritos() >= Disciplina.MAX_INSCRITOS) {
            disciplina.setStatus(StatusDisciplina.LOTADA);
        }
        disciplinaRepository.save(disciplina);

        // Notifica o sistema de cobrancas.
        cobrancaService.gerarParaMatricula(matricula);

        return matricula;
    }

    /** Cancela a inscricao de um aluno em uma disciplina dentro do periodo. */
    public Matricula cancelar(String alunoId, String disciplinaId) {
        PeriodoMatricula periodo = periodoService.exigirPeriodoAberto();

        Matricula matricula = matriculaRepository
                .findByAlunoIdAndSemestre(alunoId, periodo.getSemestre())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "O aluno nao possui matricula no semestre " + periodo.getSemestre() + "."));

        if (!matricula.contemDisciplina(disciplinaId)) {
            throw new RegraNegocioException("O aluno nao esta matriculado nesta disciplina.");
        }

        matricula.getItens().removeIf(i -> i.getDisciplinaId().equals(disciplinaId));
        matricula = matriculaRepository.save(matricula);

        disciplinaRepository.findById(disciplinaId).ifPresent(d -> {
            d.setInscritos(Math.max(0, d.getInscritos() - 1));
            if (d.getStatus() == StatusDisciplina.LOTADA && d.getInscritos() < Disciplina.MAX_INSCRITOS) {
                d.setStatus(StatusDisciplina.ABERTA);
            }
            disciplinaRepository.save(d);
        });

        cobrancaService.gerarParaMatricula(matricula);
        return matricula;
    }

    public Matricula buscarDoAluno(String alunoId, String semestre) {
        return matriculaRepository.findByAlunoIdAndSemestre(alunoId, semestre)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Matricula nao encontrada para o aluno no semestre " + semestre + "."));
    }

    public List<Matricula> listarDoAluno(String alunoId) {
        return matriculaRepository.findByAlunoId(alunoId);
    }

    /** Lista as matriculas que contemplam uma disciplina (consulta do professor). */
    public List<Matricula> listarPorDisciplina(String disciplinaId) {
        return matriculaRepository.findByItensDisciplinaId(disciplinaId);
    }
}
