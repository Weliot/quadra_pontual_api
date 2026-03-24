package br.com.quadrapontual.quadra_pontual_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Estabelecimento;
import br.com.quadrapontual.quadra_pontual_backend.dto.CreateEstabelecimentoDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.EstabelecimentoResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.EstabelecimentoRepository;

@Service
public class EstabelecimentoService {

    private final EstabelecimentoRepository estabelecimentoRepository;

    public EstabelecimentoService(EstabelecimentoRepository estabelecimentoRepository) {
        this.estabelecimentoRepository = estabelecimentoRepository;
    }

    public boolean existsById(Long id) {
        
        if (id == null) {
            return false;
        }

        return estabelecimentoRepository.existsById(id);
    }

    public List<EstabelecimentoResponseDTO> findByUsuarioId(Long idUsuario) {

        List<Estabelecimento> estabelecimento = estabelecimentoRepository.findByUsuarioId(idUsuario);
        
        return estabelecimento.stream().map(e -> EstabelecimentoResponseDTO.builder()
                .id(e.getId())
                .nome(e.getNome())
                .endereco(e.getEndereco())
                .inicioFuncionamento(e.getInicioFuncionamento())
                .fimFuncionamento(e.getFimFuncionamento())
                .usuarioId(e.getUsuarioId())
                .build()).toList();
    }

    public EstabelecimentoResponseDTO findByIdEstabelecimento(Long idEstabelecimento) {

        if (idEstabelecimento != null && estabelecimentoRepository.existsById(idEstabelecimento)) {
            Estabelecimento estabelecimentoEncontrado = estabelecimentoRepository.findById(idEstabelecimento).orElse(null);

        return EstabelecimentoResponseDTO.builder()
                .id(estabelecimentoEncontrado.getId())
                .nome(estabelecimentoEncontrado.getNome())
                .endereco(estabelecimentoEncontrado.getEndereco())
                .inicioFuncionamento(estabelecimentoEncontrado.getInicioFuncionamento())
                .fimFuncionamento(estabelecimentoEncontrado.getFimFuncionamento())
                .usuarioId(estabelecimentoEncontrado.getUsuarioId())
                .build();
        }

        return null;
    }

    public String createEstabelecimento(CreateEstabelecimentoDTO createEstabelecimentoDTO) {        
        
        Estabelecimento estabelecimento = Estabelecimento.builder()
                .nome(createEstabelecimentoDTO.getNomeEstabelecimento())
                .endereco(createEstabelecimentoDTO.getEnderecoEstabelecimento())
                .inicioFuncionamento(createEstabelecimentoDTO.getInicioFuncionamento())
                .fimFuncionamento(createEstabelecimentoDTO.getFimFuncionamento())
                .usuarioId(createEstabelecimentoDTO.getUsuarioId())
                .build();

        if (estabelecimento != null) {
                estabelecimentoRepository.save(estabelecimento);
            }

        return "Estabelecimento criado com sucesso!";
    }

    public String deleteEstabelecimentoById(Long idEstabelecimento) {
        if (idEstabelecimento != null && estabelecimentoRepository.existsById(idEstabelecimento)) {
            estabelecimentoRepository.deleteById(idEstabelecimento);
            return "Estabelecimento deletado com sucesso!";
        }
        return "ID do estabelecimento é obrigatório ou estabelecimento não encontrado!";
    }

}
