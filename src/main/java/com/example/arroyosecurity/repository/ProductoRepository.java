package com.example.arroyosecurity.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.arroyosecurity.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    // Método para el endpoint "Listar Productos por debajo de x unidades" 
    List<Producto> findByStockLessThan(int stock);
    Optional<Producto> findByNombre(String nombre);
}