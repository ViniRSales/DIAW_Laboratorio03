package br.pucminas.diaw.matriculas.repository;

import br.pucminas.diaw.matriculas.model.Cobranca;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CobrancaRepository extends MongoRepository<Cobranca, String> {

    List<Cobranca> findByAlunoId(String alunoId);
}
