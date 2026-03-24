package br.com.quadrapontual.quadra_pontual_backend.dto.response;

import java.sql.Time;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EstabelecimentoResponseDTO {

    private Long id;
    private String nome;
    private String endereco;
    private Time inicioFuncionamento;
    private Time fimFuncionamento;
    private Long usuarioId;
    
}
