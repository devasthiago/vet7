package br.com.vet7.repository;

import br.com.vet7.model.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MensagemRepository extends JpaRepository<Mensagem, Long> {
    List<Mensagem> findAllByOrderByCriadaEmDesc();

    List<Mensagem> findTop5ByOrderByCriadaEmDesc();
}
