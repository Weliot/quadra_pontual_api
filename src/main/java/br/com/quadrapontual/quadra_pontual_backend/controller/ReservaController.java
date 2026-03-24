package br.com.quadrapontual.quadra_pontual_backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.quadrapontual.quadra_pontual_backend.dto.CreateReservaDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.ReservaResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.ResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.service.EstabelecimentoService;
import br.com.quadrapontual.quadra_pontual_backend.service.QuadraService;
import br.com.quadrapontual.quadra_pontual_backend.service.ReservaService;
import br.com.quadrapontual.quadra_pontual_backend.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@SecurityRequirement(name= "bearerAuth")
@RequestMapping("/reservas")
@Tag(name = "Reserva", description = "Endpoints para gerenciamento de reservas")
public class ReservaController {

    private final ReservaService reservaService;

    private final UsuarioService usuarioService;

    private final QuadraService quadraService;

    private final EstabelecimentoService estabelecimentoService;

    public ReservaController(ReservaService reservaService, UsuarioService usuarioService, QuadraService quadraService, EstabelecimentoService estabelecimentoService) {
        this.reservaService = reservaService;
        this.usuarioService = usuarioService;
        this.quadraService = quadraService;
        this.estabelecimentoService = estabelecimentoService;
    }

    @Operation(summary = "Cadastrar uma nova reserva", description = "Cria uma nova reserva para um usuário em uma quadra específica.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Reserva criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Requisição inválida"),
        @ApiResponse(responseCode = "404", description = "Dados não encontrados"),
    })
    @PostMapping("/cadastrarReserva/")
    public ResponseEntity<ResponseDTO> criarReserva(@RequestBody CreateReservaDTO createReservaDTO) {
        try {

            if (!usuarioService.existsById(createReservaDTO.getIdUsuario())) {
                ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("404")
                    .message("Usuário não encontrado!")
                    .build();

                return ResponseEntity.status(404).body(responseDTO);
            }

            if (!quadraService.existsById(createReservaDTO.getIdQuadra())) {
                ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("404")
                    .message("Quadra não encontrada!")
                    .build();

                return ResponseEntity.status(404).body(responseDTO);
            }

            if (!estabelecimentoService.existsById(createReservaDTO.getIdEstabelecimento())) {
                ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("404")
                    .message("Estabelecimento não encontrado!")
                    .build();

                return ResponseEntity.status(404).body(responseDTO);
            }

            if (createReservaDTO.getIdUsuario() == null || createReservaDTO.getIdQuadra() == null || createReservaDTO.getIdEstabelecimento() == null) {
                ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("400")
                    .message("Requisição inválida: dados incompletos!")
                    .build();

                return ResponseEntity.status(400).body(responseDTO);
            }
            
            reservaService.createReserva(createReservaDTO);
            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("201")
                    .message("Reserva criada com sucesso!")
                    .build();

                return ResponseEntity.status(201).body(responseDTO);

        } catch (Exception e) {
            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("500")
                    .message("Erro ao criar reserva: " + e.getMessage())
                    .build();

                return ResponseEntity.status(500).body(responseDTO);
        }
    }

    @Operation(summary = "Listar reservas por quadra", description = "Retorna todas as reservas cadastradas para uma quadra.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Reservas listadas com sucesso"),
        @ApiResponse(responseCode = "400", description = "Requisição inválida"),
        @ApiResponse(responseCode = "404", description = "Dados não encontrados"),
    })
    @GetMapping("/listarReservasPorQuadra/{idQuadra}")
    public ResponseEntity<ResponseDTO> listarReservasPorQuadra(@PathVariable Long idQuadra) {
        try {

            if (!quadraService.existsById(idQuadra)) {
                ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("404")
                    .message("Quadra não encontrada!")
                    .build();

                return ResponseEntity.status(404).body(responseDTO);
            }

            List<ReservaResponseDTO> reservas = reservaService.findByIdQuadra(idQuadra);

            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("200")
                    .message(reservas)
                    .build();

            return ResponseEntity.status(200).body(responseDTO);

        } catch (Exception e) {
            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("500")
                    .message("Erro ao listar reservas: " + e.getMessage())
                    .build();

            return ResponseEntity.status(500).body(responseDTO);
        }
    }

    @Operation(summary = "Listar reservas por usuário", description = "Retorna todas as reservas cadastradas para um usuário.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Reservas listadas com sucesso"),
        @ApiResponse(responseCode = "400", description = "Requisição inválida"),
        @ApiResponse(responseCode = "404", description = "Dados não encontrados"),
    })
    @GetMapping("/listarReservasPorUsuario/{idUsuario}")
    public ResponseEntity<ResponseDTO> listarReservasPorUsuario(@PathVariable Long idUsuario) {
        try {

            if (!usuarioService.existsById(idUsuario)) {
                ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("404")
                    .message("Usuário não encontrado!")
                    .build();

                return ResponseEntity.status(404).body(responseDTO);
            }

            List<ReservaResponseDTO> reservas = reservaService.findByIdUsuario(idUsuario);

            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("200")
                    .message(reservas)
                    .build();

            return ResponseEntity.status(200).body(responseDTO);

        } catch (Exception e) {
            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("500")
                    .message("Erro ao listar reservas: " + e.getMessage())
                    .build();

            return ResponseEntity.status(500).body(responseDTO);
        }
    }

    @Operation(summary = "Listar reservas por usuário", description = "Retorna todas as reservas cadastradas para um usuário.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Reservas listadas com sucesso"),
        @ApiResponse(responseCode = "400", description = "Requisição inválida"),
        @ApiResponse(responseCode = "404", description = "Dados não encontrados"),
    })
    @PostMapping("/atualizarReservas/{idReserva}/status/{statusReserva}")
    public ResponseEntity<ResponseDTO> atualizarReservas(@PathVariable Long idReserva, @PathVariable String statusReserva) {
        try {

            if (!reservaService.existsById(idReserva)) {
                ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("404")
                    .message("Reserva não encontrada!")
                    .build();

                return ResponseEntity.status(404).body(responseDTO);
            }

            reservaService.updateReservaStatus(idReserva, statusReserva);

            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("200")
                    .message("Status da reserva atualizado com sucesso!")
                    .build();

            return ResponseEntity.status(200).body(responseDTO);

        } catch (Exception e) {
            ResponseDTO responseDTO = ResponseDTO.builder()
                    .status("500")
                    .message("Erro ao listar reservas: " + e.getMessage())
                    .build();

            return ResponseEntity.status(500).body(responseDTO);
        }
    }
}
