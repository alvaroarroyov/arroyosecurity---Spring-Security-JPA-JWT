package com.example.arroyosecurity.controller;

import com.example.arroyosecurity.model.Comentarios;
import com.example.arroyosecurity.repository.ComentariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/comentarios")
public class ComentarioController {

    @Autowired
    private ComentariosRepository comentariosRepository;

    /**
     * Endpoint ii: Listar Comentarios de una fecha en adelante 
     * Ejemplo de Petición: GET /api/comentarios?fecha=2025-06-01
     */
    @GetMapping
    public List<Comentarios> listarComentariosPorFecha(
            @RequestParam("fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return comentariosRepository.findByFechaAfter(fecha); // 
    }
}