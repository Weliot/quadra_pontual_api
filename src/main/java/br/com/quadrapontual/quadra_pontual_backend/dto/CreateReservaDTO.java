package br.com.quadrapontual.quadra_pontual_backend.dto;

import java.sql.Date;
import java.sql.Time;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateReservaDTO {

    @NotBlank(message = "A data da reserva é obrigatória")
    private Date dataReserva;

    @NotBlank(message = "O horário de início é obrigatório")
    private Time horarioInicio;

    @NotBlank(message = "O horário de fim é obrigatório")
    private Time horarioFim;

    @NotBlank(message = "O ID do usuário é obrigatório")
    private Long idUsuario;

    @NotBlank(message = "O ID da quadra é obrigatório")
    private Long idQuadra;

    @NotBlank(message = "O ID do estabelecimento é obrigatório")
    private Long idEstabelecimento;

    @NotBlank(message = "O valor da reserva é obrigatório")
    private Double valorReserva;
    
}
