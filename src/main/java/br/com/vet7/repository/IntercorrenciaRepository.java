package br.com.vet7.repository;

import br.com.vet7.model.Intercorrencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IntercorrenciaRepository extends JpaRepository<Intercorrencia, Long> {
    List<Intercorrencia> findByAnimalIdOrderByDataRegistroDesc(Long animalId);

    List<Intercorrencia> findTop5ByOrderByDataRegistroDesc();
}
