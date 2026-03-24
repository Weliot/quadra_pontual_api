package br.com.quadrapontual.quadra_pontual_backend.service;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Quadra;
import br.com.quadrapontual.quadra_pontual_backend.domain.model.Reserva;
import br.com.quadrapontual.quadra_pontual_backend.dto.CreateReservaDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.ReservaResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.QuadraRepository;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.ReservaRepository;
import br.com.quadrapontual.quadra_pontual_backend.service.helper.HelperService;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;

    private final HelperService helperService;

    private final QuadraRepository quadraRepository;

    public ReservaService(ReservaRepository reservaRepository, HelperService helperService, QuadraRepository quadraRepository) {
        this.reservaRepository = reservaRepository;
        this.helperService = helperService;
        this.quadraRepository = quadraRepository;
    }

    public boolean existsById(Long idReserva) {
        if (idReserva != null) {
            return reservaRepository.existsById(idReserva);
        }
        return false;
    }

    public List<ReservaResponseDTO> findByIdUsuario(Long idUsuario) {

        List<Reserva> reservas = reservaRepository.findByIdUsuario(idUsuario);

        return reservas.stream().map(reserva -> ReservaResponseDTO.builder()
                .idReserva(reserva.getIdReserva())
                .dataReserva(reserva.getDataReserva())
                .horarioInicio(reserva.getHorarioInicio())
                .horarioFim(reserva.getHorarioFim())
                .idUsuario(reserva.getIdUsuario())
                .idQuadra(reserva.getIdQuadra())
                .idEstabelecimento(reserva.getIdEstabelecimento())
                .valorReserva(reserva.getValorReserva())
                .statusReserva(reserva.getStatusReserva())
                .build()).toList();
    }

    public List<ReservaResponseDTO> findByIdQuadra(Long idQuadra) {

        List<Reserva> reservas = reservaRepository.findByIdQuadra(idQuadra);

        return reservas.stream().map(reserva -> ReservaResponseDTO.builder()
                .idReserva(reserva.getIdReserva())
                .dataReserva(reserva.getDataReserva())
                .horarioInicio(reserva.getHorarioInicio())
                .horarioFim(reserva.getHorarioFim())
                .idUsuario(reserva.getIdUsuario())
                .idQuadra(reserva.getIdQuadra())
                .idEstabelecimento(reserva.getIdEstabelecimento())
                .valorReserva(reserva.getValorReserva())
                .statusReserva(reserva.getStatusReserva())
                .build()).toList();
    }

    public List<ReservaResponseDTO> findByIdEstabelecimento(Long idEstabelecimento) {

        List<Reserva> reservas = reservaRepository.findByIdEstabelecimento(idEstabelecimento);

        return reservas.stream().map(reserva -> ReservaResponseDTO.builder()
                .idReserva(reserva.getIdReserva())
                .dataReserva(reserva.getDataReserva())
                .horarioInicio(reserva.getHorarioInicio())
                .horarioFim(reserva.getHorarioFim())
                .idUsuario(reserva.getIdUsuario())
                .idQuadra(reserva.getIdQuadra())
                .idEstabelecimento(reserva.getIdEstabelecimento())
                .valorReserva(reserva.getValorReserva())
                .statusReserva(reserva.getStatusReserva())
                .build()).toList();
    }

    public List<ReservaResponseDTO> findByReservaStatusAndIdQuadra(String statusReserva, Long idQuadra) {

        List<Reserva> reservas = reservaRepository.findByStatusReservaAndIdQuadra(statusReserva, idQuadra);

        return reservas.stream().map(reserva -> ReservaResponseDTO.builder()
                .idReserva(reserva.getIdReserva())
                .dataReserva(reserva.getDataReserva())
                .horarioInicio(reserva.getHorarioInicio())
                .horarioFim(reserva.getHorarioFim())
                .idUsuario(reserva.getIdUsuario())
                .idQuadra(reserva.getIdQuadra())
                .idEstabelecimento(reserva.getIdEstabelecimento())
                .valorReserva(reserva.getValorReserva())
                .statusReserva(reserva.getStatusReserva())
                .build()).toList();
    }

    public List<ReservaResponseDTO> findByDataReserva(Date dataReserva) {

        List<Reserva> reservas = reservaRepository.findByDataReserva(dataReserva);

        return reservas.stream().map(reserva -> ReservaResponseDTO.builder()
                .idReserva(reserva.getIdReserva())
                .dataReserva(reserva.getDataReserva())
                .horarioInicio(reserva.getHorarioInicio())
                .horarioFim(reserva.getHorarioFim())
                .idUsuario(reserva.getIdUsuario())
                .idQuadra(reserva.getIdQuadra())
                .idEstabelecimento(reserva.getIdEstabelecimento())
                .valorReserva(reserva.getValorReserva())
                .statusReserva(reserva.getStatusReserva())
                .build()).toList();
    }

    public String createReserva(CreateReservaDTO createReservaDTO) {

        if (createReservaDTO.getIdUsuario() == null || createReservaDTO.getIdQuadra() == null || createReservaDTO.getIdEstabelecimento() == null) {
            return "Requisição inválida: dados incompletos!";
        }

        if (createReservaDTO.getIdQuadra() != null) {

            Long idQuadra = createReservaDTO.getIdQuadra();
            if (idQuadra == null) {
                return "Quadra não encontrada!";
            }
            Quadra quadra = quadraRepository.findById(idQuadra).orElse(null);

            Double valorReserva = helperService.valorReserva(createReservaDTO.getHorarioInicio(), createReservaDTO.getHorarioFim(), quadra.getValorHora());

            Reserva novaReserva = new Reserva();
            novaReserva.setIdUsuario(createReservaDTO.getIdUsuario());
            novaReserva.setIdQuadra(createReservaDTO.getIdQuadra());
            novaReserva.setIdEstabelecimento(createReservaDTO.getIdEstabelecimento());
            novaReserva.setDataReserva(createReservaDTO.getDataReserva());
            novaReserva.setHorarioInicio(createReservaDTO.getHorarioInicio());
            novaReserva.setHorarioFim(createReservaDTO.getHorarioFim());
            novaReserva.setValorReserva(valorReserva);
            novaReserva.setStatusReserva("0");

            reservaRepository.save(novaReserva);

            return "Reserva criada com sucesso!";
        }
        return "Quadra não encontrada!";
    }

    public String updateReservaStatus(Long idReserva, String statusReserva) {

        if (idReserva == null || statusReserva == null || statusReserva.isEmpty()) {
            return "Requisição inválida: dados incompletos!";
        }

        Reserva reserva = reservaRepository.findById(idReserva).orElse(null);
        if (reserva != null) {
            reserva.setStatusReserva(statusReserva);
            reservaRepository.save(reserva);
            return "Status da reserva atualizado com sucesso!";
        }

        return "Reserva não encontrada!";
    }
}
