package br.com.quadrapontual.quadra_pontual_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.quadrapontual.quadra_pontual_backend.dto.response.ResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.service.AcessoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/auth")
@Tag(name = "Auth", description = "Endpoint de geração de token")
public class AutorizarAcessoController {

    private final AcessoService acessoService;

    public AutorizarAcessoController (AcessoService acessoService) {
        this.acessoService = acessoService;
    }


    @Operation(summary = "Gerar Token de Acesso", description = "Retorna o token para autorizar chamada de demais APIs")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso!"),
        @ApiResponse(responseCode = "400", description = "Dado obrigatório não preenchido"),
        @ApiResponse(responseCode = "404", description = "Dado incorreto!"),
        @ApiResponse(responseCode = "500", description = "Erro ao gerar token")})
    @PostMapping("gerarTokenAutorizacao/nomeUsuario/{nomeUsuario}/chaveUsuraio/{chaveUsuario}")
    public ResponseEntity<ResponseDTO> gerarToken (@PathVariable String nomeUsuario, @PathVariable String chaveUsuario) {

        try {
            if (nomeUsuario == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("ID do usuário é obrigatório!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            if (chaveUsuario == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("Chave do usuário é obrigatória!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            if (!chaveUsuario.equals("123456abc")) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("404")
                    .message("Chave do usuário incorreta!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(acessoService.gerarAuthToken(nomeUsuario, chaveUsuario))
                    .build();

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao gerar token! " + e.getMessage())
                .build();

            return ResponseEntity.status(500).body(response);
        }

    };
   
}
