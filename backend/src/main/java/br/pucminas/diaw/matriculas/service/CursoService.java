package br.pucminas.diaw.matriculas.service;

import br.pucminas.diaw.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.diaw.matriculas.model.Curso;
import br.pucminas.diaw.matriculas.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Regras de cadastro e consulta de cursos. */
@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public Curso criar(Curso curso) {
        curso.setId(null);
        return cursoRepository.save(curso);
    }

    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    public Curso buscarPorId(String id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso nao encontrado: " + id));
    }

    public Curso atualizar(String id, Curso dados) {
        Curso curso = buscarPorId(id);
        curso.setNome(dados.getNome());
        curso.setCreditos(dados.getCreditos());
        curso.setDisciplinaIds(dados.getDisciplinaIds());
        return cursoRepository.save(curso);
    }

    public void remover(String id) {
        if (!cursoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Curso nao encontrado: " + id);
        }
        cursoRepository.deleteById(id);
    }
}
