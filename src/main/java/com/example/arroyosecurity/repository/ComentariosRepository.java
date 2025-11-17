package com.example.arroyosecurity.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.arroyosecurity.model.Comentarios;

public interface ComentariosRepository extends JpaRepository<Comentarios, Integer> {
    // Método para el endpoint "Listar Comentarios de una fecha en adelante" 
    List<Comentarios> findByFechaAfter(LocalDate fecha);
}