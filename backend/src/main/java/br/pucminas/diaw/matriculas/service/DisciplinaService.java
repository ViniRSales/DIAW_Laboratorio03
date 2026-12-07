package br.pucminas.diaw.matriculas.service;

import br.pucminas.diaw.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.diaw.matriculas.model.Disciplina;
import br.pucminas.diaw.matriculas.model.StatusDisciplina;
import br.pucminas.diaw.matriculas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Regras de cadastro e consulta de disciplinas, incluindo a apuracao do
 * status (ATIVA ou CANCELADA) ao final do periodo de matriculas.
 */
@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository) {
        this.disciplinaRepository = disciplinaRepository;
    }

    public Disciplina criar(Disciplina disciplina) {
        disciplina.setId(null);
        disciplina.setInscritos(0);
        disciplina.setStatus(StatusDisciplina.ABERTA);
        return disciplinaRepository.save(disciplina);
    }

    public List<Disciplina> listar() {
        return disciplinaRepository.findAll();
    }

    public List<Disciplina> listarPorCurso(String cursoId) {
        return disciplinaRepository.findByCursoId(cursoId);
    }

    public List<Disciplina> listarPorProfessor(String professorId) {
        return disciplinaRepository.findByProfessorId(professorId);
    }

    public Disciplina buscarPorId(String id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina nao encontrada: " + id));
    }

    public Disciplina atualizar(String id, Disciplina dados) {
        Disciplina d = buscarPorId(id);
        d.setCodigo(dados.getCodigo());
        d.setNome(dados.getNome());
        d.setCreditos(dados.getCreditos());
        d.setProfessorId(dados.getProfessorId());
        d.setCursoId(dados.getCursoId());
        return disciplinaRepository.save(d);
    }

    public void remover(String id) {
        if (!disciplinaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Disciplina nao encontrada: " + id);
        }
        disciplinaRepository.deleteById(id);
    }

    /**
     * Apura o status final de todas as disciplinas apos o fechamento do periodo.
     * Disciplinas com pelo menos 3 inscritos ficam ATIVAS; as demais, CANCELADAS.
     */
    public void apurarStatusFinal() {
        List<Disciplina> disciplinas = disciplinaRepository.findAll();
        for (Disciplina d : disciplinas) {
            if (d.getInscritos() >= Disciplina.MIN_INSCRITOS) {
                d.setStatus(StatusDisciplina.ATIVA);
            } else {
                d.setStatus(StatusDisciplina.CANCELADA);
            }
        }
        disciplinaRepository.saveAll(disciplinas);
    }
}
