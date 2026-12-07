package br.pucminas.diaw.matriculas.repository;

import br.pucminas.diaw.matriculas.model.TipoUsuario;
import br.pucminas.diaw.matriculas.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByUsername(String username);

    boolean existsByUsername(String username);

    List<Usuario> findByTipo(TipoUsuario tipo);
}
