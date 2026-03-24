package br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Reserva;

@Repository
public interface  ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByIdUsuario(Long idUsuario);

    List<Reserva> findByIdQuadra(Long idQuadra);

    List<Reserva> findByIdEstabelecimento(Long idEstabelecimento);

    List<Reserva> findByStatusReservaAndIdQuadra(String statusReserva, Long idQuadra);

    List<Reserva> findByDataReserva(Date dataReserva);
    
}
