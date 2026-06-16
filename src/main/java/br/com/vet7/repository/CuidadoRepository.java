package br.com.vet7.repository;

import br.com.vet7.model.Cuidado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CuidadoRepository extends JpaRepository<Cuidado, Long> {
    List<Cuidado> findByAnimalIdOrderByDataPrevistaAsc(Long animalId);

    List<Cuidado> findByConcluidoFalseOrderByDataPrevistaAsc();

    List<Cuidado> findTop5ByConcluidoFalseOrderByDataPrevistaAsc();

    long countByConcluidoFalseAndDataPrevistaLessThanEqual(LocalDate dataPrevista);
}
