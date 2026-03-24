package br.com.quadrapontual.quadra_pontual_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.quadrapontual.quadra_pontual_backend.dto.CreateQuadraDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.ResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.service.QuadraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@SecurityRequirement (name= "bearerAuth")
@RequestMapping("/quadras")
@Tag(name = "Quadra", description = "Endpoints relacionados às quadras dos estabelecimentos")
public class QuadraController {

    private final QuadraService quadraService;

    public QuadraController(QuadraService quadraService) {
        this.quadraService = quadraService;
    }

    @Operation(summary = "Consulta as quadras de um estabelecimento", description = "Retorna as quadras associadas a um estabelecimento específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao recuperar quadras"),
        @ApiResponse(responseCode = "400", description = "ID do estabelecimento é obrigatório"),
        @ApiResponse(responseCode = "404", description = "Estabelecimento ou quadras não encontrados"),
        @ApiResponse(responseCode = "500", description = "Erro ao recuperar quadras")})
    @GetMapping("/quadrasPorEstabelecimento/{idEstabelecimento}")
    public ResponseEntity<ResponseDTO> findQuadrasByEstabelecimento(Long idEstabelecimento) {

        try {
            if (idEstabelecimento == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("404")
                    .message("ID do estabelecimento é obrigatório!")
                    .build();

                return ResponseEntity.status(404).body(response);                
            }

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(quadraService.findByIdEstabelecimento(idEstabelecimento))
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao recuperar quadras.")
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(summary = "Consultar quadra", description = "Retorna os dados da quadra com o ID informado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucesso ao recuperar quadra"),
        @ApiResponse(responseCode = "400", description = "ID da quadra é obrigatório"),
        @ApiResponse(responseCode = "404", description = "Quadra não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro ao recuperar quadra")})
    @GetMapping("/quadraPorId/{idQuadra}")
    public ResponseEntity<ResponseDTO> findQuadraById(Long idQuadra) {

        try {
            if (idQuadra == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("ID da quadra é obrigatório!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            if (!quadraService.existsById(idQuadra)) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("404")
                    .message("Quadra não encontrada!")
                    .build();

                return ResponseEntity.status(404).body(response);                
            }

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(quadraService.findByIdQuadra(idQuadra))
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao recuperar quadra.")
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(summary = "Cadastrar quadra", description = "Cadastra uma nova quadra com os dados fornecidos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Quadra criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Todos os campos são obrigatórios para criar uma quadra"),
        @ApiResponse(responseCode = "404", description = "Estabelecimento não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro ao criar quadra")})
    @PostMapping("/cadastrarQuadra")
    public ResponseEntity<ResponseDTO> createQuadra(@RequestBody CreateQuadraDTO createQuadraDTO) {

        try {
            if (createQuadraDTO.getNome() == null || createQuadraDTO.getTipoPiso() == null || createQuadraDTO.getValorHora() == null || createQuadraDTO.getIdEstabelecimento() == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("Todos os campos são obrigatórios para criar uma quadra!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message(quadraService.createQuadra(createQuadraDTO))
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao criar quadra.")
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(summary = "Deletar quadra", description = "Deleta uma quadra existente com base no ID fornecido")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Quadra deletada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Quadra não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro ao deletar quadra")})
    @DeleteMapping("/deletarQuadra/{idQuadra}")
    public ResponseEntity<ResponseDTO> deleteQuadra(Long idQuadra) {

        try {
            if (idQuadra == null) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("400")
                    .message("ID da quadra é obrigatório!")
                    .build();

                return ResponseEntity.status(400).body(response);                
            }

            if (!quadraService.existsById(idQuadra)) {
                ResponseDTO response = ResponseDTO.builder()
                    .status("404")
                    .message("Quadra não encontrada!")
                    .build();

                return ResponseEntity.status(404).body(response);                
            }

            quadraService.deleteQuadra(idQuadra);

            ResponseDTO response = ResponseDTO.builder()
                    .status("200")
                    .message("Quadra deletada com sucesso!")
                    .build();

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ResponseDTO response = ResponseDTO.builder()
                .status("500")
                .message("Erro ao deletar quadra.")
                .build();

            return ResponseEntity.status(500).body(response);
        }
    }

}
