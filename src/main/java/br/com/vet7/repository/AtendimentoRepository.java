package br.com.vet7.repository;

import br.com.vet7.model.Atendimento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AtendimentoRepository extends JpaRepository<Atendimento, Long> {
    List<Atendimento> findTop5ByOrderByCriadoEmDesc();

    long countByStatus(String status);
}
