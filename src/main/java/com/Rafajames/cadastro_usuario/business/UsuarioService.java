package com.Rafajames.cadastro_usuario.business;

import com.Rafajames.cadastro_usuario.infraestructure.entitys.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 
import com.Rafajames.cadastro_usuario.infraestructure.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    
    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository; 
    }

    @Transactional 
    public Usuario salvarUsuario(Usuario usuario) {
        // Se o usuário já tiver ID, ele é atualizado. Se não, é salvo.
        return repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
             () -> new RuntimeException("Email não encontrado: " + email)
        );
    }

    // O @Transactional é opcional aqui, pois repository.delete() já é transacional.
    public void deletarUsuarioPorEmail(String email){
        Usuario usuarioEntity = buscarUsuarioPorEmail(email); 
        repository.delete(usuarioEntity); 
    }

    @Transactional
    public void atualizarUsuarioPorEmail(String email, Usuario usuarioNovosDados) {
        // 1. Busca a entidade existente
        Usuario usuarioEntity = buscarUsuarioPorEmail(email);
        
        boolean isUpdated = false;

        // 2. Aplica as mudanças
        // Atualiza o nome
        if (usuarioNovosDados.getNome() != null && !usuarioNovosDados.getNome().isBlank()) {
            usuarioEntity.setNome(usuarioNovosDados.getNome());
            isUpdated = true;
        }

        // Atualiza o email (e verifica a unicidade e se é diferente do atual)
        if (usuarioNovosDados.getEmail() != null && !usuarioNovosDados.getEmail().isBlank() 
            && !usuarioNovosDados.getEmail().equals(usuarioEntity.getEmail())) {
            
            // VERIFICAÇÃO DE UNICIDADE ADICIONADA: 
            if (repository.findByEmail(usuarioNovosDados.getEmail()).isPresent()) {
                 throw new RuntimeException("O novo email já está em uso por outro usuário.");
            }
            
            usuarioEntity.setEmail(usuarioNovosDados.getEmail());
            isUpdated = true;
        }

        // 3. Persiste (o save dentro de @Transactional aproveita o dirty checking)
        if (isUpdated) {
             repository.save(usuarioEntity); 
        }
    }
}