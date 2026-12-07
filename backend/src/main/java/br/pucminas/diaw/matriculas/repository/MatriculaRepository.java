package br.pucminas.diaw.matriculas.repository;

import br.pucminas.diaw.matriculas.model.Matricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {

    Optional<Matricula> findByAlunoIdAndSemestre(String alunoId, String semestre);

    List<Matricula> findByAlunoId(String alunoId);

    List<Matricula> findBySemestre(String semestre);

    List<Matricula> findByItensDisciplinaId(String disciplinaId);
}
