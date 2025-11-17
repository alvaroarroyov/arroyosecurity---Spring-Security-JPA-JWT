package com.example.arroyosecurity.controller;

import com.example.arroyosecurity.model.CarritoDeCompras;
import com.example.arroyosecurity.model.Producto;
import com.example.arroyosecurity.model.Usuario;
import com.example.arroyosecurity.repository.CarritoDeComprasRepository;
import com.example.arroyosecurity.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    @Autowired
    private CarritoDeComprasRepository carritoRepository;

    /**
     * Endpoint: Crear Carrito 
     * Requiere seguridad. El body debe ser una lista de IDs de producto.
     * Ejemplo de Petición: POST /api/carrito
     * Body (JSON)
     */
    @PostMapping
    public CarritoDeCompras crearCarrito(@RequestBody List<Integer> idProductos, Principal principal) {
        // Obtenemos el email (username) del usuario autenticado
        String userEmail = principal.getName(); 
        return carritoService.crearCarrito(idProductos, userEmail); 
    }

    /**
     * Endpoint: Listar productos del carrito 
     * Requiere seguridad y valida que el carrito pertenezca al usuario logueado.
     * Ejemplo de Petición: GET /api/carrito/1/productos
     */
    @GetMapping("/{id}/productos")
    public List<Producto> listarProductosDelCarrito(@PathVariable Integer id, Principal principal) {
        // 1. Obtener el usuario logueado
        Usuario usuarioLogueado = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // 2. Buscar el carrito por ID
        CarritoDeCompras carrito = carritoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado"));

        // 3. Validar que el carrito pertenezca al usuario logueado 
        if (!carrito.getUsuario().getIdUsuario().equals(usuarioLogueado.getIdUsuario())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tienes permiso para ver este carrito");
        }

        // 4. Devolver los productos
        return carrito.getProductos();
    }
}