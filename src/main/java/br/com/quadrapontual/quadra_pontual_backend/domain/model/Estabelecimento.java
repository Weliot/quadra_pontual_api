package br.com.quadrapontual.quadra_pontual_backend.domain.model;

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
@Table(name = "TB_ESTABELECIMENTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Estabelecimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 200)
    private String nome;

    @Column(name = "endereco", nullable = false, length = 100)
    private String endereco;

    @Column(name = "inicio_funcionamento", nullable = false)
    private Time inicioFuncionamento;

    @Column(name = "fim_funcionamento", nullable = true)
    private Time fimFuncionamento;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

}
