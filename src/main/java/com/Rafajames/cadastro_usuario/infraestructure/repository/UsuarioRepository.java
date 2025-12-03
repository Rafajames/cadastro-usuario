package com.Rafajames.cadastro_usuario.infraestructure.repository;

import java.util.Optional;

import com.Rafajames.cadastro_usuario.infraestructure.entitys.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;
// *** IMPORT CORRETO: Usa o Transactional do Spring Framework ***
import org.springframework.transaction.annotation.Transactional; 
import org.springframework.data.jpa.repository.Modifying; // *** IMPORT ESSENCIAL ADICIONADO ***
import org.springframework.stereotype.Repository;

// Assumindo que a entidade Usuario está no pacote correto, não precisa de import aqui
// O JpaRepository está tipado corretamente (Usuario, Integer), indicando que o ID é um Integer.

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
    // Método de consulta padrão, não precisa de anotações adicionais.
    Optional<Usuario> findByEmail(String email);

    // *** CORREÇÃO: Adicionado @Modifying para indicar que é uma query de exclusão/modificação ***
    @Transactional // Usando org.springframework.transaction.annotation.Transactional
    @Modifying   
    void deleteByEmail(String email);
}