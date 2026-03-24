package br.com.quadrapontual.quadra_pontual_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.quadrapontual.quadra_pontual_backend.dto.CreateUsuarioDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.ResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@SecurityRequirement(name= "bearerAuth")
@RequestMapping("/usuarios")
@Tag(name = "Usuário", description = "Endpoints relacionados a usuários")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(summary = "Consulta o usuário pelo CPF", description = "Retorna os dados do usuário com o CPF informado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao recuperar usuário"),
        @ApiResponse(responseCode = "400", description = "CPF do usuário é obrigatório"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro ao recuperar usuário")})
    @GetMapping("/usuarioPorcpf/{cpfUsuario}")
    public ResponseEntity<ResponseDTO> findByCpfUsuario(String cpfUsuario) {

        try {
            if (cpfUsuario == null || cpfUsuario.isEmpty()) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("404")
                    .message("CPF do usuário é obrigatório!")
                    .build();

                return ResponseEntity.status(404).body(response);                
            }

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(usuarioService.findByCpfUsuario(cpfUsuario))
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao recuperar usuário.")
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(summary = "Cadastrar um novo usuário", description = "Cria um novo usuário com os dados fornecidos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao cadastrar usuário"),
        @ApiResponse(responseCode = "400", description = "Campos obrigatórios ausentes ou inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro ao cadastrar usuário")})
    @PostMapping("/cadastrar")
    public ResponseEntity<ResponseDTO> createUsuario(@RequestBody CreateUsuarioDTO createUsuarioDTO) {

        try {
            if (createUsuarioDTO.getCpfUsuario() == null || createUsuarioDTO.getCpfUsuario().isEmpty() ||
                createUsuarioDTO.getEmailUsuario() == null || createUsuarioDTO.getEmailUsuario().isEmpty() ||
                createUsuarioDTO.getNomeUsuario() == null || createUsuarioDTO.getNomeUsuario().isEmpty() ||
                createUsuarioDTO.getSenhaUsuario() == null || createUsuarioDTO.getSenhaUsuario().isEmpty() ||
                createUsuarioDTO.getTelefoneUsuario() == null || createUsuarioDTO.getTelefoneUsuario().isEmpty() ||
                createUsuarioDTO.getTipoUsuario() == null || createUsuarioDTO.getTipoUsuario().isEmpty()) {
                
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("Todos os campos são obrigatórios!")
                    .build();

                return ResponseEntity.status(400).body(response);
            }

            if (usuarioService.existsByCpf(createUsuarioDTO.getCpfUsuario())) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("CPF já cadastrado!")
                    .build();

                return ResponseEntity.status(400).body(response);
            }

            if (usuarioService.existsByEmail(createUsuarioDTO.getEmailUsuario())) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("Email já cadastrado!")
                    .build();

                return ResponseEntity.status(400).body(response);
            }

            String result = usuarioService.createUsuario(createUsuarioDTO);

            ResponseDTO response = ResponseDTO.builder()
                .status("200")
                .message(result)
                .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao cadastrar usuário.")
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }
    
}
