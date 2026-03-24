package br.com.quadrapontual.quadra_pontual_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import br.com.quadrapontual.quadra_pontual_backend.domain.model.Usuario;
import br.com.quadrapontual.quadra_pontual_backend.dto.CreateUsuarioDTO;
import br.com.quadrapontual.quadra_pontual_backend.dto.response.UsuarioResponseDTO;
import br.com.quadrapontual.quadra_pontual_backend.infrastructure.persistence.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Value("${spring.datasource.password.encoder.secret}")
    private String secretKey;
    @Autowired
    private final UsuarioRepository usuarioRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean existsById(Long idUsuario) {
        if (idUsuario != null) {
            return usuarioRepository.existsById(idUsuario);
        }
        return false;
    }

    public boolean existsByCpf(String cpfUsuario) {
        return usuarioRepository.existsByCpfUsuario(cpfUsuario);
    }

    public boolean existsByEmail(String emailUsuario) {
        return usuarioRepository.existsByEmailUsuario(emailUsuario);
    }

    public String createUsuario(CreateUsuarioDTO createUsuarioDTO) {

        if (existsByCpf(createUsuarioDTO.getCpfUsuario())) {
            return "CPF já cadastrado!";
        }

        if (existsByEmail(createUsuarioDTO.getEmailUsuario())) {
            return "Email já cadastrado!";
        }

        String senhaComChave = createUsuarioDTO.getSenhaUsuario() + secretKey;

        Usuario novoUsuario = Usuario.builder()
            .nomeUsuario(createUsuarioDTO.getNomeUsuario())
            .emailUsuario(createUsuarioDTO.getEmailUsuario())
            .senhaUsuario(passwordEncoder.encode(senhaComChave))
            .telefoneUsuario(createUsuarioDTO.getTelefoneUsuario())
            .cpfUsuario(createUsuarioDTO.getCpfUsuario())
            .tipoUsuario(createUsuarioDTO.getTipoUsuario())
            .statusUsuario("0")
            .build();

            if (novoUsuario != null) {
                usuarioRepository.save(novoUsuario);
            } else {
                return "Erro ao criar usuário!";
            }

        return "Usuário criado com sucesso!";
    }

    public UsuarioResponseDTO findByCpfUsuario(String cpfUsuario) {
        
        Usuario usuariosEncontrado = usuarioRepository.findByCpfUsuario(cpfUsuario);

        if (usuariosEncontrado == null) {
            return null;
        }

        return UsuarioResponseDTO.builder()
            .idUsuario(usuariosEncontrado.getIdUsuario())
            .nomeUsuario(usuariosEncontrado.getNomeUsuario())
            .emailUsuario(usuariosEncontrado.getEmailUsuario())
            .telefoneUsuario(usuariosEncontrado.getTelefoneUsuario())
            .cpfUsuario(usuariosEncontrado.getCpfUsuario())
            .tipoUsuario(usuariosEncontrado.getTipoUsuario())
            .statusUsuario(usuariosEncontrado.getStatusUsuario())
            .build();
    }

    public String updateUsuario(Usuario usuario) {

        if (!existsByCpf(usuario.getCpfUsuario())) {
            return "CPF não cadastrado!";
        }

        String senhaComChave = usuario.getSenhaUsuario() + secretKey;

        Usuario novoUsuario = Usuario.builder()
            .idUsuario(usuario.getIdUsuario())
            .nomeUsuario(usuario.getNomeUsuario())
            .emailUsuario(usuario.getEmailUsuario())
            .senhaUsuario(passwordEncoder.encode(senhaComChave))
            .telefoneUsuario(usuario.getTelefoneUsuario())
            .cpfUsuario(usuario.getCpfUsuario())
            .tipoUsuario(usuario.getTipoUsuario())
            .statusUsuario(usuario.getStatusUsuario())
            .build();

            if (novoUsuario != null) {
                usuarioRepository.save(novoUsuario);
            } else {
                return "Erro ao atualizar dados do usuário!";
            }

        return "Usuário atualizado com sucesso!";
    }


}