package br.com.quadrapontual.quadra_pontual_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QuadraResponseDTO {

    private Long id;
    private String nome;
    private String tipoPiso;
    private Double valorHora;
    private String status;
    private Long idEstabelecimento;
    
}
