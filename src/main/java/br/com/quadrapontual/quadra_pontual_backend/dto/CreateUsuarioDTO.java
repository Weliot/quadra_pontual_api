package br.com.quadrapontual.quadra_pontual_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUsuarioDTO {

    @NotBlank(message = "O nome do usuário é obrigatório")
    private String nomeUsuario;

    @NotBlank(message = "O email do usuário é obrigatório")
    private String emailUsuario;

    @NotBlank(message = "A senha do usuário é obrigatória")
    private String senhaUsuario;

    @NotBlank(message = "O telefone do usuário é obrigatório")
    private String telefoneUsuario;

    @NotBlank(message = "O CPF do usuário é obrigatório")
    private String cpfUsuario;

    @NotBlank(message = "O tipo do usuário é obrigatório")
    private String tipoUsuario;
    
}
