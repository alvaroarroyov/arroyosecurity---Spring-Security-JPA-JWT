package com.example.arroyosecurity.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "comentarios")
public class Comentarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idComentario; 

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Producto producto; 

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario; 

    private String comentario; 
    
    // Almacenamos la fecha como LocalDate para poder filtrar 
    private LocalDate fecha; 
}
