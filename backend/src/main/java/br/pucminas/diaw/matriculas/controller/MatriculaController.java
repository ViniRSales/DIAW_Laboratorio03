package br.pucminas.diaw.matriculas.controller;

import br.pucminas.diaw.matriculas.dto.InscricaoRequest;
import br.pucminas.diaw.matriculas.model.Matricula;
import br.pucminas.diaw.matriculas.model.Usuario;
import br.pucminas.diaw.matriculas.service.MatriculaService;
import br.pucminas.diaw.matriculas.service.PeriodoMatriculaService;
import br.pucminas.diaw.matriculas.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

/**
 * Operacoes de matricula. O aluno atua sobre a propria matricula; o professor
 * consulta os alunos matriculados em cada disciplina.
 */
@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;
    private final PeriodoMatriculaService periodoService;
    private final UsuarioService usuarioService;

    public MatriculaController(MatriculaService matriculaService,
                               PeriodoMatriculaService periodoService,
                               UsuarioService usuarioService) {
        this.matriculaService = matriculaService;
        this.periodoService = periodoService;
        this.usuarioService = usuarioService;
    }

    private String alunoIdAtual(Principal principal) {
        Usuario usuario = usuarioService.buscarPorUsername(principal.getName());
        return usuario.getId();
    }

    /** Inscreve o aluno autenticado em uma disciplina. */
    @PostMapping("/inscrever")
    @PreAuthorize("hasRole('ALUNO')")
    public Matricula inscrever(@Valid @RequestBody InscricaoRequest req, Principal principal) {
        return matriculaService.inscrever(alunoIdAtual(principal), req.disciplinaId(), req.tipo());
    }

    /** Cancela a inscricao do aluno autenticado em uma disciplina. */
    @DeleteMapping("/cancelar/{disciplinaId}")
    @PreAuthorize("hasRole('ALUNO')")
    public Matricula cancelar(@PathVariable String disciplinaId, Principal principal) {
        return matriculaService.cancelar(alunoIdAtual(principal), disciplinaId);
    }

    /** Retorna a matricula do aluno autenticado no semestre corrente. */
    @GetMapping("/minha")
    @PreAuthorize("hasRole('ALUNO')")
    public ResponseEntity<Matricula> minha(Principal principal) {
        var periodo = periodoService.periodoAberto();
        if (periodo.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        try {
            return ResponseEntity.ok(
                    matriculaService.buscarDoAluno(alunoIdAtual(principal), periodo.get().getSemestre()));
        } catch (RuntimeException ex) {
            return ResponseEntity.noContent().build();
        }
    }

    /** Lista as matriculas (alunos) de uma disciplina. Consulta do professor/secretaria. */
    @GetMapping("/disciplina/{disciplinaId}")
    @PreAuthorize("hasAnyRole('PROFESSOR', 'SECRETARIA')")
    public List<Matricula> porDisciplina(@PathVariable String disciplinaId) {
        return matriculaService.listarPorDisciplina(disciplinaId);
    }
}
