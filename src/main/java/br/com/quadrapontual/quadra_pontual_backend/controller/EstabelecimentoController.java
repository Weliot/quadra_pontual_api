package br.com.quadrapontual.quadra_pontual_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.quadrapontual.quadra_pontual_backend.dto.CreateEstabelecimentoDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.ResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.service.EstabelecimentoService;
import br.com.quadrapontual.quadra_pontual_backend.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@SecurityRequirement(name= "bearerAuth")
@RequestMapping("/estabelecimentos")
@Tag(name = "Estabelecimento", description = "Endpoints relacionados a estabelecimento")
public class EstabelecimentoController {

    private final EstabelecimentoService estabelecimentoService;
    private final UsuarioService usuarioService;

    public EstabelecimentoController(EstabelecimentoService estabelecimentoService, UsuarioService usuarioService) {
        this.estabelecimentoService = estabelecimentoService;
        this.usuarioService = usuarioService;
    }

    @Operation(summary = "Consulta os estabelecimentos por ID do usuário", description = "Retorna os dados dos estabelecimentos relacionados ao ID do usuário informado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao recuperar estabelecimentos"),
        @ApiResponse(responseCode = "400", description = "ID do usuário é obrigatório"),
        @ApiResponse(responseCode = "404", description = "Usuario não encontrado para o ID informado"),
        @ApiResponse(responseCode = "500", description = "Erro ao recuperar estabelecimentos")})
    @GetMapping("/estabelecimentosPorUsuario/{idUsuario}")
    public ResponseEntity<ResponseDTO> estabelecimentosPorUsuario(@PathVariable Long idUsuario){
        try {
            if (idUsuario == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("ID do usuário é obrigatório!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            if (!usuarioService.existsById(idUsuario)) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("404")
                    .message("Usuário não encontrado para o ID informado!")
                    .build();

                return ResponseEntity.status(404).body(response);
            }

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(estabelecimentoService.findByUsuarioId(idUsuario))
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao recuperar estabelecimentos." + e.getMessage())
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(summary = "Consulta o estabelecimento por ID", description = "Retorna os dados do estabelecimento relacionado ao ID informado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao recuperar estabelecimento"),
        @ApiResponse(responseCode = "400", description = "ID do estabelecimento é obrigatório"),
        @ApiResponse(responseCode = "404", description = "Estabelecimento não encontrado para o ID informado"),
        @ApiResponse(responseCode = "500", description = "Erro ao recuperar estabelecimento")})
    @GetMapping("/estabelecimentoPorId/{idEstabelecimento}")
    public ResponseEntity<ResponseDTO> estabelecimentoPorId(@PathVariable Long idEstabelecimento) {
        try {
            if (idEstabelecimento == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("ID do estabelecimento é obrigatório!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            if (!estabelecimentoService.existsById(idEstabelecimento)) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("404")
                    .message("Estabelecimento não encontrado para o ID informado!")
                    .build();

                return ResponseEntity.status(404).body(response);
            }

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(estabelecimentoService.findByIdEstabelecimento(idEstabelecimento))
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao recuperar estabelecimento." + e.getMessage())
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(summary = "Cria um novo estabelecimento", description = "Cria um novo estabelecimento com os dados fornecidos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao criar estabelecimento"),
        @ApiResponse(responseCode = "400", description = "Campos obrigatórios ausentes ou inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro ao criar estabelecimento")})
    @PostMapping("/criarEstabelecimento")
    public ResponseEntity<ResponseDTO> createEstabelecimento(@RequestBody CreateEstabelecimentoDTO createEstabelecimentoDTO) {
        try {
            if (createEstabelecimentoDTO.getNomeEstabelecimento() == null || createEstabelecimentoDTO.getNomeEstabelecimento().isEmpty() ||
                createEstabelecimentoDTO.getEnderecoEstabelecimento() == null || createEstabelecimentoDTO.getEnderecoEstabelecimento().isEmpty() ||
                createEstabelecimentoDTO.getInicioFuncionamento() == null || createEstabelecimentoDTO.getFimFuncionamento() == null ||
                createEstabelecimentoDTO.getUsuarioId() == null) {
                
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("Todos os campos são obrigatórios!")
                    .build();

                return ResponseEntity.status(400).body(response);
            }

            String responseMessage = estabelecimentoService.createEstabelecimento(createEstabelecimentoDTO);

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(responseMessage)
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao criar estabelecimento." + e.getMessage())
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(summary = "Deletar estabelecimento", description = "Deleta um estabelecimento com base no ID fornecido")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao deletar estabelecimento"),
        @ApiResponse(responseCode = "400", description = "ID do estabelecimento é obrigatório ou estabelecimento não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro ao deletar estabelecimento")})
    @DeleteMapping("/deletarEstabelecimento/{id}")
    public ResponseEntity<ResponseDTO> deleteEstabelecimento(@PathVariable Long id) {
        try {

            if (id == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("ID do estabelecimento é obrigatório!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }
            
            String responseMessage = estabelecimentoService.deleteEstabelecimentoById(id);

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(responseMessage)
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao deletar estabelecimento." + e.getMessage())
                .build();

            return ResponseEntity.status(500).body(response);
        }
    
    }
    
}
