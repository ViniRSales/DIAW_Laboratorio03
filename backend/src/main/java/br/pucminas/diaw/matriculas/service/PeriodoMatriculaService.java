package br.pucminas.diaw.matriculas.service;

import br.pucminas.diaw.matriculas.exception.RegraNegocioException;
import br.pucminas.diaw.matriculas.model.PeriodoMatricula;
import br.pucminas.diaw.matriculas.repository.PeriodoMatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/** Gerencia a abertura e o fechamento dos periodos de matricula. */
@Service
public class PeriodoMatriculaService {

    private final PeriodoMatriculaRepository periodoRepository;
    private final DisciplinaService disciplinaService;

    public PeriodoMatriculaService(PeriodoMatriculaRepository periodoRepository,
                                   DisciplinaService disciplinaService) {
        this.periodoRepository = periodoRepository;
        this.disciplinaService = disciplinaService;
    }

    public PeriodoMatricula abrir(PeriodoMatricula periodo) {
        periodoRepository.findFirstByAbertoIsTrue().ifPresent(p -> {
            throw new RegraNegocioException(
                    "Ja existe um periodo de matriculas aberto (" + p.getSemestre() + ").");
        });
        periodo.setId(null);
        periodo.setAberto(true);
        return periodoRepository.save(periodo);
    }

    public Optional<PeriodoMatricula> periodoAberto() {
        return periodoRepository.findFirstByAbertoIsTrue();
    }

    public PeriodoMatricula exigirPeriodoAberto() {
        return periodoAberto().orElseThrow(() ->
                new RegraNegocioException("Nao ha periodo de matriculas aberto no momento."));
    }

    public List<PeriodoMatricula> listar() {
        return periodoRepository.findAll();
    }

    /**
     * Encerra o periodo aberto e dispara a apuracao do status das disciplinas
     * (ATIVA com 3+ inscritos; CANCELADA caso contrario).
     */
    public PeriodoMatricula fechar() {
        PeriodoMatricula periodo = exigirPeriodoAberto();
        periodo.setAberto(false);
        periodoRepository.save(periodo);
        disciplinaService.apurarStatusFinal();
        return periodo;
    }
}
