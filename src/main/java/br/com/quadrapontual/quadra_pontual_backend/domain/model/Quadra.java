package br.com.quadrapontual.quadra_pontual_backend.domain.model;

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
@Table(name = "TB_QUADRA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quadra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_quadra", nullable = false, length = 100)
    private String nome;

    @Column(name = "tipo_piso", nullable = false, length = 50)
    private String tipoPiso;

    @Column(name = "valor_hora", nullable = false)
    private Double valorHora;

    @Column(name = "status", nullable = true)
    private String status;

    @Column(name = "id_estabelecimento", nullable = false)
    private Long idEstabelecimento;

}