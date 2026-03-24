package br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Quadra;

@Repository
public interface QuadraRepository extends JpaRepository<Quadra, Long> {

    List<Quadra> findByIdEstabelecimento(Long idEstabelecimento);
   
}