package br.com.quadrapontual.quadra_pontual_backend.dto.response;

import java.sql.Date;
import java.sql.Time;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReservaResponseDTO {

    private Long idReserva;
    private Date dataReserva;
    private Time horarioInicio;
    private Time horarioFim;
    private Long idUsuario;
    private Long idQuadra;
    private Long idEstabelecimento;
    private Double valorReserva;
    private String statusReserva;
    
}
