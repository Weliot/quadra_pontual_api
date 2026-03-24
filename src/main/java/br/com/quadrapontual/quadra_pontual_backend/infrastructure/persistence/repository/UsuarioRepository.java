package br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByCpfUsuario(String cpfUsuario);
    
    boolean existsByEmailUsuario(String emailUsuario);

    Usuario findByCpfUsuario (String cpfUsuario);

}
