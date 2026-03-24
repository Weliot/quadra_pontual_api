package br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Estabelecimento;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.EstabelecimentoResponseDTO;

@Repository
public interface EstabelecimentoRepository extends JpaRepository<Estabelecimento, Long> {

    List<EstabelecimentoResponseDTO> findAllByUsuarioId(Long usuarioId);

    List<Estabelecimento> findByUsuarioId(Long usuarioId);

}
