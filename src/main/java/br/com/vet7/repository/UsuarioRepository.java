package br.com.vet7.repository;

import br.com.vet7.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findByAtivoTrueOrderByPerfilAscNomeAsc();
}
