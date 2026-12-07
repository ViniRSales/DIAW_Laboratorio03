package br.pucminas.diaw.matriculas.repository;

import br.pucminas.diaw.matriculas.model.PeriodoMatricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PeriodoMatriculaRepository extends MongoRepository<PeriodoMatricula, String> {

    Optional<PeriodoMatricula> findFirstByAbertoIsTrue();

    Optional<PeriodoMatricula> findBySemestre(String semestre);
}
