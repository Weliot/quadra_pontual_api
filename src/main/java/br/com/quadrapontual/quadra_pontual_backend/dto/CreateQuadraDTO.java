package br.com.quadrapontual.quadra_pontual_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateQuadraDTO {

    @NotBlank(message = "O nome da quadra é obrigatório")
    private String nome;

    @NotBlank(message = "O tipo de piso é obrigatório")
    private String tipoPiso;

    @NotBlank(message = "O valor da hora é obrigatório")
    private Double valorHora;

    @NotBlank(message = "O ID do estabelecimento é obrigatório")
    private Long idEstabelecimento;
        
}
