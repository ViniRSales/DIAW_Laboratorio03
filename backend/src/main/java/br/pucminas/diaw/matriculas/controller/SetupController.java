package br.pucminas.diaw.matriculas.controller;

import br.pucminas.diaw.matriculas.dto.RegistroUsuarioRequest;
import br.pucminas.diaw.matriculas.model.TipoUsuario;
import br.pucminas.diaw.matriculas.repository.UsuarioRepository;
import br.pucminas.diaw.matriculas.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Endpoint de inicializacao. Cria uma conta de secretaria padrao caso o
 * sistema ainda nao possua nenhum usuario, permitindo o primeiro acesso.
 * A partir dai, a secretaria cadastra os demais usuarios.
 */
@RestController
@RequestMapping("/api/setup")
public class SetupController {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;

    public SetupController(UsuarioRepository usuarioRepository, UsuarioService usuarioService) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/seed")
    public ResponseEntity<Map<String, String>> seed() {
        if (usuarioRepository.count() > 0) {
            return ResponseEntity.ok(Map.of("mensagem", "Sistema ja inicializado."));
        }
        usuarioService.criar(new RegistroUsuarioRequest(
                "Secretaria Academica", "secretaria", "secretaria123",
                TipoUsuario.SECRETARIA, null, null));
        return ResponseEntity.ok(Map.of(
                "mensagem", "Usuario inicial criado.",
                "username", "secretaria",
                "senha", "secretaria123"));
    }
}
