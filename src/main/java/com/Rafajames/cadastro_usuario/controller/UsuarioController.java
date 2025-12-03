package com.Rafajames.cadastro_usuario.controller;

import com.Rafajames.cadastro_usuario.business.UsuarioService;
import com.Rafajames.cadastro_usuario.infraestructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {
    
    // Injeção de dependência via construtor gerado pelo @RequiredArgsConstructor
    private final UsuarioService usuarioService; 

    /**
     * Endpoint para salvar um novo usuário.
     * Mapeado para POST /usuario
     */
    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        // *** CORREÇÃO: Chamando o método em camelCase (salvarUsuario) ***
        usuarioService.salvarUsuario(usuario); 
        // ***************************************************************
        
        // Retorna status 201 CREATED (melhor prática para criação)
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    
    /**
     * Endpoint para buscar um usuário por email.
     * Mapeado para GET /usuario?email={valor}
     */
    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String email) {
        // Método correto e status 200 OK
        Usuario usuario = usuarioService.buscarUsuarioPorEmail(email);
        return ResponseEntity.ok(usuario);
    }

    /**
     * Endpoint para deletar um usuário por email.
     * Mapeado para DELETE /usuario?email={valor}
     */
    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email) {
        // Chamada correta ao método do serviço
        usuarioService.deletarUsuarioPorEmail(email);
        // Retorna status 204 NO CONTENT (melhor prática para deleção bem-sucedida)
        return ResponseEntity.noContent().build();
    }

    /**
     * Endpoint para atualizar um usuário por email.
     * Mapeado para PUT /usuario?email={valor}
     */
    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorEmail(
        @RequestParam String email,
        @RequestBody Usuario usuario
    ) {
        // Método correto
        usuarioService.atualizarUsuarioPorEmail(email, usuario);
        // Retorna status 200 OK (ou 204 NO CONTENT, ambos são aceitáveis para PUT)
        return ResponseEntity.ok().build();
    }
}