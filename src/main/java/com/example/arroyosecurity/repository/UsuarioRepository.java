package com.example.arroyosecurity.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.arroyosecurity.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Método para que Spring Security encuentre al usuario por su email 
    Optional<Usuario> findByCorreoElectronico(String correoElectronico);
    Optional<Usuario> findByNombre(String nombre);
}