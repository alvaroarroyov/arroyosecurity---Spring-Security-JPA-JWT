package com.example.arroyosecurity.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "ordenes_de_compra")
public class OrdenDeCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idOrden; // [cite: 41]

    @ManyToMany
    @JoinTable(
        name = "orden_productos",
        joinColumns = @JoinColumn(name = "id_orden"),
        inverseJoinColumns = @JoinColumn(name = "id_producto")
    )
    private List<Producto> productos; // [cite: 42, 53]

    private double subtotal; // [cite: 43]
    private double impuestos; // [cite: 44]
    private double envio; // [cite: 46]
    private double total; // [cite: 47]
}