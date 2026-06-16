package br.com.vet7.repository;

import br.com.vet7.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByNomeContainingIgnoreCaseOrRacaContainingIgnoreCaseOrPropriedadeContainingIgnoreCase(
            String nome,
            String raca,
            String propriedade
    );
}
