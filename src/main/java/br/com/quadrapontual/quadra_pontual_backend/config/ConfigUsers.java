package br.com.quadrapontual.quadra_pontual_backend.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Estabelecimento;
import br.com.quadrapontual.quadra_pontual_backend.domain.model.Quadra;
import br.com.quadrapontual.quadra_pontual_backend.domain.model.Usuario;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.EstabelecimentoRepository;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.QuadraRepository;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.UsuarioRepository;

/*Classe de configuração de usuários iniciais para teste */

@Configuration
public class ConfigUsers {

    @Autowired
    private EstabelecimentoRepository estabelecimentoRepository;
    @Autowired
    private QuadraRepository quadraRepository;
    @Autowired
    private UsuarioRepository UsuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${spring.datasource.password.encoder.secret}")
    private String secretKey;
    
    void criarUsuariosIniciais() {

        Usuario usuarioInicial = Usuario.builder()
            .nomeUsuario("Teste Principal")
            .emailUsuario("teste.principal@quadrapontual.com")
            .senhaUsuario(passwordEncoder.encode("12345678" + secretKey))
            .cpfUsuario("00000000000")
            .telefoneUsuario("11999999999")
            .tipoUsuario("1")
            .statusUsuario("0")
            .build();

            if (usuarioInicial != null) {
                UsuarioRepository.saveAndFlush(usuarioInicial);
            }

        if (usuarioInicial != null) {
            Estabelecimento estabelecimentoInicial = Estabelecimento.builder()
                .nome("Esporte Center")
                .endereco("Rua Principal, 123")
                .inicioFuncionamento(java.sql.Time.valueOf("05:00:00"))
                .fimFuncionamento(java.sql.Time.valueOf("23:00:00"))
                .usuarioId(usuarioInicial.getIdUsuario())
                .build();

                if (estabelecimentoInicial != null) {
                    estabelecimentoRepository.saveAndFlush(estabelecimentoInicial);
                }
        

        if (estabelecimentoInicial != null) {
            Quadra quadraInicial = Quadra.builder()
                .nome("Quadra 1")
                .tipoPiso("Areia")
                .valorHora(60.00)
                .status("0")
                .idEstabelecimento(estabelecimentoInicial.getId())
                .build();
            
                if (quadraInicial != null) {
                    quadraRepository.saveAndFlush(quadraInicial);
                }
            }
        }
    };

    public String verificarUsuariosCriados() throws AssertionError {

        // Verificar se o estabelecimento foi criado
        Estabelecimento estabelecimentoVerificado = estabelecimentoRepository.findById(1L).orElse(null);

        // Verificar se a quadra foi criada
        Quadra quadraVerificada = quadraRepository.findById(1L).orElse(null);

        try {
            
            assert estabelecimentoVerificado != null : "Estabelecimento não encontrado";
            assert quadraVerificada != null : "Quadra não encontrada";

            return "Usuários iniciais criados com sucesso! ID Estabelecimento: " + estabelecimentoVerificado.getId() + ", ID Quadra: " + quadraVerificada.getId();

        } catch (AssertionError e) {

            return "Erro ao verificar usuários iniciais: " + e.getMessage();
        }
    }

    @Bean
    public String criarEVerificarUsuariosIniciais() {

        criarUsuariosIniciais();

        Estabelecimento estabelecimento = estabelecimentoRepository.findAll().stream().findFirst().orElse(null);
        Quadra quadra = quadraRepository.findAll().stream().findFirst().orElse(null);

        if (estabelecimento == null || quadra == null) {
            return "Erro: Não foi possível criar os usuários iniciais.";
        }

        return verificarUsuariosCriados();
    }
    
}
