package br.pucminas.diaw.matriculas.controller;

import br.pucminas.diaw.matriculas.model.Cobranca;
import br.pucminas.diaw.matriculas.model.Usuario;
import br.pucminas.diaw.matriculas.service.CobrancaService;
import br.pucminas.diaw.matriculas.service.UsuarioService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

/** Consulta de cobrancas geradas para os alunos. */
@RestController
@RequestMapping("/api/cobrancas")
public class CobrancaController {

    private final CobrancaService cobrancaService;
    private final UsuarioService usuarioService;

    public CobrancaController(CobrancaService cobrancaService, UsuarioService usuarioService) {
        this.cobrancaService = cobrancaService;
        this.usuarioService = usuarioService;
    }

    /** Cobrancas do aluno autenticado. */
    @GetMapping("/minhas")
    @PreAuthorize("hasRole('ALUNO')")
    public List<Cobranca> minhas(Principal principal) {
        Usuario aluno = usuarioService.buscarPorUsername(principal.getName());
        return cobrancaService.listarPorAluno(aluno.getId());
    }

    /** Cobrancas de um aluno especifico. Consulta da secretaria. */
    @GetMapping("/aluno/{alunoId}")
    @PreAuthorize("hasRole('SECRETARIA')")
    public List<Cobranca> porAluno(@PathVariable String alunoId) {
        return cobrancaService.listarPorAluno(alunoId);
    }
}
