package br.pucminas.diaw.matriculas.dto;

import br.pucminas.diaw.matriculas.model.TipoUsuario;
import br.pucminas.diaw.matriculas.model.Usuario;

/** Dados publicos de um usuario (sem a senha). */
public record UsuarioResponse(
        String id,
        String nome,
        String username,
        TipoUsuario tipo,
        String matricula,
        String departamento
) {
    public static UsuarioResponse de(Usuario u) {
        return new UsuarioResponse(
                u.getId(), u.getNome(), u.getUsername(), u.getTipo(),
                u.getMatricula(), u.getDepartamento());
    }
}
