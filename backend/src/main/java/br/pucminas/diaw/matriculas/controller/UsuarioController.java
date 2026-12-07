package br.pucminas.diaw.matriculas.controller;

import br.pucminas.diaw.matriculas.dto.RegistroUsuarioRequest;
import br.pucminas.diaw.matriculas.dto.UsuarioResponse;
import br.pucminas.diaw.matriculas.model.TipoUsuario;
import br.pucminas.diaw.matriculas.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Cadastro e consulta de usuarios. Acesso restrito a secretaria. */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> criar(@Valid @RequestBody RegistroUsuarioRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(UsuarioResponse.de(usuarioService.criar(req)));
    }

    @GetMapping
    public List<UsuarioResponse> listar(@RequestParam(required = false) TipoUsuario tipo) {
        var usuarios = (tipo == null) ? usuarioService.listar() : usuarioService.listarPorTipo(tipo);
        return usuarios.stream().map(UsuarioResponse::de).toList();
    }

    @GetMapping("/{id}")
    public UsuarioResponse buscar(@PathVariable String id) {
        return UsuarioResponse.de(usuarioService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable String id) {
        usuarioService.remover(id);
        return ResponseEntity.noContent().build();
    }
}
