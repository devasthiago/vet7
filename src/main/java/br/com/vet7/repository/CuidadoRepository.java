package br.com.vet7.repository;

import br.com.vet7.model.Cuidado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuidadoRepository extends JpaRepository<Cuidado, Long> {
}