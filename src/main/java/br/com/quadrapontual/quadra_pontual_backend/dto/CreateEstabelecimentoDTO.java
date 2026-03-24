package br.com.quadrapontual.quadra_pontual_backend.dto;

import java.sql.Time;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEstabelecimentoDTO {

    @NotBlank (message = "O nome do estabelecimento é obrigatório.")
    private String nomeEstabelecimento;

    @NotBlank (message = "O endereço do estabelecimento é obrigatório.")
    private String enderecoEstabelecimento;

    @NotBlank (message = "O horário de início de funcionamento é obrigatório.")
    private Time inicioFuncionamento;

    @NotBlank (message = "O horário de fim de funcionamento é obrigatório.")
    private Time fimFuncionamento;

    @NotBlank (message = "O ID do usuário é obrigatório.")
    private Long usuarioId;
    
}
