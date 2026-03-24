package br.com.quadrapontual.quadra_pontual_backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Estabelecimento;
import br.com.quadrapontual.quadra_pontual_backend.domain.model.Quadra;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.EstabelecimentoRepository;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.QuadraRepository;

@SpringBootTest // Inicia o contexto do Spring para o teste e conecta no Oracle
class QuadraPontualBackEndApplicationTests {

    @Autowired
    private QuadraRepository quadraRepository;
    @Autowired
    private EstabelecimentoRepository estabelecimentoRepository;

    @Test
    void consultarEstabelecimentoQuadra() {

        Quadra quadraSalva = quadraRepository.findById(1L).get();
        assertEquals(1L, quadraSalva.getId());
        assertEquals("Quadra 1", quadraSalva.getNome());
        assertEquals("Areia", quadraSalva.getTipoPiso());
        assertEquals(60.00, quadraSalva.getValorHora());
        assertEquals("0", quadraSalva.getStatus());
		assertEquals(1L, quadraSalva.getIdEstabelecimento());
        

        assertNotNull(estabelecimentoRepository.findById(1L));
        Estabelecimento estabelecimentoSalvo = estabelecimentoRepository.findById(1L).get();
        assertEquals(1L, estabelecimentoSalvo.getId());
        assertEquals("Esporte Center", estabelecimentoSalvo.getNome());
        assertEquals("Rua Principal, 123", estabelecimentoSalvo.getEndereco());
        assertEquals(java.sql.Time.valueOf("05:00:00"), estabelecimentoSalvo.getInicioFuncionamento());
        assertEquals(java.sql.Time.valueOf("23:00:00"), estabelecimentoSalvo.getFimFuncionamento());
        
        System.out.println("Estabelecimento " + estabelecimentoSalvo.getNome() + " e Quadra " + quadraSalva.getNome() + " encontrados com sucesso!");
    }
}
