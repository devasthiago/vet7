package br.com.vet7.repository;

import br.com.vet7.model.Intercorrencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IntercorrenciaRepository extends JpaRepository<Intercorrencia, Long> {
}