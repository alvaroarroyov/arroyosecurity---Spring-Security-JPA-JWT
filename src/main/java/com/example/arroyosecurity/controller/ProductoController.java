package com.example.arroyosecurity.controller;

import com.example.arroyosecurity.model.Producto;
import com.example.arroyosecurity.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    /**
     * Endpoint i: Listar Productos por debajo de x unidades 
     * Ejemplo de Petición: GET /api/productos?stock=20
     */
    @GetMapping
    public List<Producto> listarProductosPorStock(@RequestParam("stock") int stock) {
        return productoRepository.findByStockLessThan(stock); 
    }
}