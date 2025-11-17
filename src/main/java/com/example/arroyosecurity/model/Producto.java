
package com.example.arroyosecurity.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;

    private String nombre; 
    @Column(length = 512) // Damos más espacio para descripciones
    private String descripcion; 
    private double precio; 
    private int stock; 
}