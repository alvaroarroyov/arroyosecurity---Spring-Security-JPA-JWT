package com.example.arroyosecurity.service;

import com.example.arroyosecurity.model.CarritoDeCompras;
import com.example.arroyosecurity.model.Producto;
import com.example.arroyosecurity.model.Usuario;
import com.example.arroyosecurity.repository.CarritoDeComprasRepository;
import com.example.arroyosecurity.repository.ProductoRepository;
import com.example.arroyosecurity.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {

    @Autowired
    private CarritoDeComprasRepository carritoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Lógica para crear un carrito y descontar stock.
     */
    @Transactional // Asegura que si algo falla, se reviertan los cambios (ej. no se descuente stock)
    public CarritoDeCompras crearCarrito(List<Integer> idProductos, String userEmail) {
        // 1. Obtener al usuario logueado
        Usuario usuario = usuarioRepository.findByCorreoElectronico(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        CarritoDeCompras carrito = new CarritoDeCompras();
        carrito.setUsuario(usuario); // 
        
        List<Producto> productosDelCarrito = new ArrayList<>();
        double subtotal = 0;

        // 2. Procesar cada producto
        for (Integer idProducto : idProductos) {
            Producto producto = productoRepository.findById(idProducto)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + idProducto));

            // 3. Descontar del stock 
            if (producto.getStock() > 0) {
                producto.setStock(producto.getStock() - 1); 
                productoRepository.save(producto); // Actualiza el stock en la BD
                
                productosDelCarrito.add(producto);
                subtotal += producto.getPrecio();
            } else {
                // Manejar el caso de que no haya stock
                throw new RuntimeException("No hay stock para el producto: " + producto.getNombre());
            }
        }

        carrito.setProductos(productosDelCarrito);
        carrito.setSubtotal(subtotal);
        // Lógica de impuestos (ejemplo 19%)
        carrito.setImpuestos(subtotal * 0.19); 

        return carritoRepository.save(carrito);
    }
}