package br.com.quadrapontual.quadra_pontual_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Quadra;
import br.com.quadrapontual.quadra_pontual_backend.dto.CreateQuadraDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.QuadraResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.QuadraRepository;

@Service
public class QuadraService {

    private final QuadraRepository quadraRepository;

    public QuadraService(QuadraRepository quadraRepository) {
        this.quadraRepository = quadraRepository;}
    
    public boolean existsById(Long id) {
        if (id == null) {
            return false;
        }
        return quadraRepository.existsById(id);
    }

    public List<QuadraResponseDTO> findByIdEstabelecimento(Long idEstabelecimento) {
        
        List<Quadra> quadrasDoEstabelecimento = quadraRepository.findByIdEstabelecimento(idEstabelecimento);
        
        return quadrasDoEstabelecimento.stream().map(q -> QuadraResponseDTO.builder()
                .id(q.getId())
                .nome(q.getNome())
                .tipoPiso(q.getTipoPiso())
                .valorHora(q.getValorHora())
                .status(q.getStatus())
                .idEstabelecimento(q.getIdEstabelecimento())
                .build()).toList();
    }

    public QuadraResponseDTO findByIdQuadra(Long idQuadra) {
        
        if (idQuadra != null && quadraRepository.existsById(idQuadra)) {
            Quadra quadraEncontrada = quadraRepository.findById(idQuadra).orElse(null);

            return QuadraResponseDTO.builder()
                    .id(quadraEncontrada.getId())
                    .nome(quadraEncontrada.getNome())
                    .tipoPiso(quadraEncontrada.getTipoPiso())
                    .valorHora(quadraEncontrada.getValorHora())
                    .status(quadraEncontrada.getStatus())
                    .idEstabelecimento(quadraEncontrada.getIdEstabelecimento())
                    .build();
        }

        return null;
    }

    public String createQuadra(CreateQuadraDTO createQuadraDTO) {
        
        if (createQuadraDTO != null) {
            
            Quadra quadra = Quadra.builder()
                    .nome(createQuadraDTO.getNome())
                    .tipoPiso(createQuadraDTO.getTipoPiso())
                    .valorHora(createQuadraDTO.getValorHora())
                    .status("0")
                    .idEstabelecimento(createQuadraDTO.getIdEstabelecimento())
                    .build();

            if (quadra.getNome() == null || quadra.getTipoPiso() == null || quadra.getValorHora() == null || quadra.getIdEstabelecimento() == null) {
                return "Todos os campos são obrigatórios para criar uma quadra.";
            }
                    
            quadraRepository.save(quadra);

            return "Quadra criada com sucesso!";
        }

        return "Não foi possível criar a quadra.";
    }

    public String deleteQuadra(Long idQuadra) {

        if (idQuadra == null) {
            return "O ID da quadra é obrigatório para deletar.";
        }

        if (!quadraRepository.existsById(idQuadra)) {
            return "A quadra com o ID fornecido não existe.";
        }
        
        quadraRepository.deleteById(idQuadra);
        
        return "Quadra deletada com sucesso!";
    }   
    
}
