package br.pucminas.diaw.matriculas.controller;

import br.pucminas.diaw.matriculas.model.PeriodoMatricula;
import br.pucminas.diaw.matriculas.service.PeriodoMatriculaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Gerencia os periodos de matricula. Abertura/fechamento: secretaria. */
@RestController
@RequestMapping("/api/periodos")
public class PeriodoController {

    private final PeriodoMatriculaService periodoService;

    public PeriodoController(PeriodoMatriculaService periodoService) {
        this.periodoService = periodoService;
    }

    @GetMapping
    public List<PeriodoMatricula> listar() {
        return periodoService.listar();
    }

    @GetMapping("/aberto")
    public ResponseEntity<PeriodoMatricula> aberto() {
        return periodoService.periodoAberto()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<PeriodoMatricula> abrir(@RequestBody PeriodoMatricula periodo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(periodoService.abrir(periodo));
    }

    @PostMapping("/fechar")
    @PreAuthorize("hasRole('SECRETARIA')")
    public PeriodoMatricula fechar() {
        return periodoService.fechar();
    }
}
