package br.pucminas.diaw.matriculas.service;

import br.pucminas.diaw.matriculas.exception.RegraNegocioException;
import br.pucminas.diaw.matriculas.model.Disciplina;
import br.pucminas.diaw.matriculas.model.ItemMatricula;
import br.pucminas.diaw.matriculas.model.Matricula;
import br.pucminas.diaw.matriculas.model.PeriodoMatricula;
import br.pucminas.diaw.matriculas.model.StatusDisciplina;
import br.pucminas.diaw.matriculas.model.TipoInscricao;
import br.pucminas.diaw.matriculas.repository.DisciplinaRepository;
import br.pucminas.diaw.matriculas.repository.MatriculaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MatriculaServiceTest {

    @Mock MatriculaRepository matriculaRepository;
    @Mock DisciplinaRepository disciplinaRepository;
    @Mock PeriodoMatriculaService periodoService;
    @Mock CobrancaService cobrancaService;

    @InjectMocks MatriculaService matriculaService;

    private PeriodoMatricula periodo;

    @BeforeEach
    void setUp() {
        periodo = new PeriodoMatricula("2026/1", LocalDate.now(), LocalDate.now().plusDays(10));
    }

    private Disciplina disciplinaAberta(String id) {
        Disciplina d = new Disciplina("COD" + id, "Disciplina " + id, 4, "curso1");
        d.setId(id);
        d.setStatus(StatusDisciplina.ABERTA);
        d.setInscritos(0);
        return d;
    }

    @Test
    void inscreveAlunoQuandoPeriodoAbertoEDisciplinaDisponivel() {
        when(periodoService.exigirPeriodoAberto()).thenReturn(periodo);
        when(disciplinaRepository.findById("d1")).thenReturn(Optional.of(disciplinaAberta("d1")));
        when(matriculaRepository.findByAlunoIdAndSemestre("aluno1", "2026/1")).thenReturn(Optional.empty());
        when(matriculaRepository.save(any(Matricula.class))).thenAnswer(inv -> {
            Matricula m = inv.getArgument(0);
            m.setId("m1");
            return m;
        });

        Matricula resultado = matriculaService.inscrever("aluno1", "d1", TipoInscricao.OBRIGATORIA);

        assertThat(resultado.getItens()).hasSize(1);
        assertThat(resultado.getItens().get(0).getTipo()).isEqualTo(TipoInscricao.OBRIGATORIA);
    }

    @Test
    void recusaQuintaDisciplinaObrigatoria() {
        when(periodoService.exigirPeriodoAberto()).thenReturn(periodo);
        when(disciplinaRepository.findById("d5")).thenReturn(Optional.of(disciplinaAberta("d5")));

        Matricula cheia = new Matricula("aluno1", "2026/1");
        cheia.setId("m1");
        for (int i = 1; i <= Matricula.MAX_OBRIGATORIAS; i++) {
            cheia.getItens().add(new ItemMatricula("obr" + i, TipoInscricao.OBRIGATORIA));
        }
        when(matriculaRepository.findByAlunoIdAndSemestre("aluno1", "2026/1")).thenReturn(Optional.of(cheia));

        assertThatThrownBy(() ->
                matriculaService.inscrever("aluno1", "d5", TipoInscricao.OBRIGATORIA))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("obrigatorias");
    }

    @Test
    void recusaInscricaoEmDisciplinaLotada() {
        when(periodoService.exigirPeriodoAberto()).thenReturn(periodo);
        Disciplina lotada = disciplinaAberta("d1");
        lotada.setInscritos(Disciplina.MAX_INSCRITOS);
        lotada.setStatus(StatusDisciplina.LOTADA);
        when(disciplinaRepository.findById("d1")).thenReturn(Optional.of(lotada));

        assertThatThrownBy(() ->
                matriculaService.inscrever("aluno1", "d1", TipoInscricao.OBRIGATORIA))
                .isInstanceOf(RegraNegocioException.class);
    }
}
