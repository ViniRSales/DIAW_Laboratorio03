package br.pucminas.diaw.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Usuario do sistema. Todos os usuarios (alunos, professores e secretaria)
 * possuem login e senha usados para validacao do acesso.
 *
 * O campo {@link #tipo} funciona como discriminador do perfil, evitando a
 * necessidade de colecoes separadas no MongoDB.
 */
@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;

    private String nome;

    /** Login unico usado para autenticacao. */
    @Indexed(unique = true)
    private String username;

    /** Senha ja codificada (BCrypt). Nunca armazenar em texto puro. */
    private String senha;

    private TipoUsuario tipo;

    /** Matricula institucional, preenchida quando o usuario e um aluno. */
    private String matricula;

    /** Area de atuacao, preenchida quando o usuario e um professor. */
    private String departamento;

    public Usuario() {
    }

    public Usuario(String nome, String username, String senha, TipoUsuario tipo) {
        this.nome = nome;
        this.username = username;
        this.senha = senha;
        this.tipo = tipo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    public void setTipo(TipoUsuario tipo) {
        this.tipo = tipo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}
