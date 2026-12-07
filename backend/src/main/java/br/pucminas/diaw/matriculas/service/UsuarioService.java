package br.pucminas.diaw.matriculas.service;

import br.pucminas.diaw.matriculas.dto.RegistroUsuarioRequest;
import br.pucminas.diaw.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.diaw.matriculas.exception.RegraNegocioException;
import br.pucminas.diaw.matriculas.model.TipoUsuario;
import br.pucminas.diaw.matriculas.model.Usuario;
import br.pucminas.diaw.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/** Regras de cadastro e consulta de usuarios. */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario criar(RegistroUsuarioRequest req) {
        if (usuarioRepository.existsByUsername(req.username())) {
            throw new RegraNegocioException("Ja existe um usuario com o login '" + req.username() + "'.");
        }
        Usuario usuario = new Usuario(req.nome(), req.username(),
                passwordEncoder.encode(req.senha()), req.tipo());
        usuario.setMatricula(req.matricula());
        usuario.setDepartamento(req.departamento());
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public List<Usuario> listarPorTipo(TipoUsuario tipo) {
        return usuarioRepository.findByTipo(tipo);
    }

    public Usuario buscarPorId(String id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario nao encontrado: " + id));
    }

    public Usuario buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario nao encontrado: " + username));
    }

    public void remover(String id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Usuario nao encontrado: " + id);
        }
        usuarioRepository.deleteById(id);
    }
}
