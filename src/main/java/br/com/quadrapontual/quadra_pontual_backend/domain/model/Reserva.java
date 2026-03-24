package br.com.quadrapontual.quadra_pontual_backend.domain.model;

import java.sql.Date;
import java.sql.Time;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_RESERVA")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReserva;

    @Column(name = "data_reserva", nullable = false)
    private Date dataReserva;

    @Column(name = "horario_inicio", nullable = false)
    private Time horarioInicio;

    @Column(name = "horario_fim", nullable = false)
    private Time horarioFim;

    @Column(name = "id_usuario", nullable = false)
    private Long idUsuario;

    @Column(name = "id_quadra", nullable = false)
    private Long idQuadra;

    @Column(name = "id_estabelecimento", nullable = false)
    private Long idEstabelecimento;

    @Column(name = "valor_reserva", nullable = true)
    private Double valorReserva;

    @Column(name = "status_reserva", nullable = false)
    private String statusReserva;

}
