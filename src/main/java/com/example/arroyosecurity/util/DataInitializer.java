package com.example.arroyosecurity.util;

import com.example.arroyosecurity.model.Comentarios;
import com.example.arroyosecurity.model.Producto;
import com.example.arroyosecurity.model.Usuario;
import com.example.arroyosecurity.repository.ComentariosRepository;
import com.example.arroyosecurity.repository.ProductoRepository;
import com.example.arroyosecurity.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ComentariosRepository comentariosRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Inyectamos el encriptador

    @Override
    public void run(String... args) throws Exception {
        // Solo cargar si la base de datos está vacía
        if (usuarioRepository.count() == 0) {
            cargarUsuarios();
        }
        if (productoRepository.count() == 0) {
            cargarProductos();
        }
        if (comentariosRepository.count() == 0) {
            cargarComentarios();
        }
    }

    private void cargarUsuarios() {
        List<Usuario> usuarios = List.of(
            // Usuarios 
            crearUsuario("Juan Pérez", "juan.perez@email.com", "Qwerty123", "Carrera 45 #10-20", "Tarjeta de crédito"),
            crearUsuario("Ana Gómez", "ana.gomez@email.com", "Pass456", "Calle 21 #35-50", "PayPal"),
            crearUsuario("Carlos Ruiz", "carlos.ruiz@email.com", "Segura789", "Avenida Principal #100", "Transferencia bancaria"),
            crearUsuario("Sofía Martínez", "sofia.martinez@email.com", "Clave987", "Calle 8 #20-30", "Efectivo"),
            crearUsuario("Diego Fernández", "diego.fernandez@email.com", "Contra654", "Carrera 77 #40-60", "Tarjeta débito"),
            crearUsuario("Lucía Rodríguez", "lucia.r@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Andrés Ramírez", "andres.r@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("María García", "maria.g@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Javier Martínez", "javier.m@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Carolina López", "carolina.l@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Daniel Castro", "daniel.c@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Paola Herrera", "paola.h@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Esteban Rojas", "esteban.r@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Fernanda Sánchez", "fernanda.s@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Camilo Torres", "camilo.t@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Gabriela Suárez", "gabriela.s@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Raúl Espinosa", "raul.e@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Verónica Mendoza", "veronica.m@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Fabio Jiménez", "fabio.j@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Ricardo Vargas", "ricardo.v@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Silvia Gómez", "silvia.g@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Martín Aguilar", "martin.a@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Valentina Pérez", "valentina.p@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("José Ramírez", "jose.r@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Natalia Correa", "natalia.c@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Julio Fernández", "julio.f@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Amanda Castro", "amanda.c@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Pedro Duarte", "pedro.d@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Isabela Medina", "isabela.m@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Oscar Rodríguez", "oscar.r@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Cristina Vargas", "cristina.v@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Mario Hernández", "mario.h@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Sofía Ramírez", "sofia.r@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Andrea Gutiérrez", "andrea.g@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Pablo Medina", "pablo.m@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Patricia López", "patricia.l@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Gonzalo Espinoza", "gonzalo.e@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Elena Herrera", "elena.h@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Diego Soto", "diego.s@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Miguel Rojas", "miguel.r@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Estefanía Carrillo", "estefania.c@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Manuel Vargas", "manuel.v@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Luisa Mejía", "luisa.m@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Victoria Torres", "victoria.t@email.com", "pass123", "Calle Falsa 123", "PayPal"),
            crearUsuario("Federico Montoya", "federico.m@email.com", "pass123", "Calle Falsa 123", "PayPal")          );
          
          usuarioRepository.saveAll(usuarios);
    }
        

    private Usuario crearUsuario(String nombre, String email, String pass, String dir, String pago) {
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setCorreoElectronico(email);
        // IMPORTANTE: Encriptamos la contraseña al crearla
        u.setContraseña(passwordEncoder.encode(pass)); 
        u.setDireccion(dir);
        u.setMetodoDePago(pago);
        return u;
    }

    private void cargarProductos() {
        // Productos
        List<Producto> productos = List.of(
            crearProducto("Laptop", "Portátil con pantalla Full HD y SSD de 512GB", 89999, 10),
            crearProducto("Smartphone", "Teléfono con cámara de 108MP y carga rápida", 49950, 20),
            crearProducto("Tablet", "Dispositivo con pantalla táctil de 10 pulgadas", 29999, 15),
            crearProducto("Auriculares", "Audífonos inalámbricos con cancelación de ruido", 12999, 25),
            crearProducto("Teclado", "Teclado mecánico con iluminación RGB", 8999, 30),
            crearProducto("Mouse", "Ratón inalámbrico con sensor óptico de alta precisión", 5999, 50),
            crearProducto("Monitor", "Pantalla LED 4K de 27 pulgadas", 49900, 12),
            crearProducto("Impresora", "Láser multifuncional con Wi-Fi", 17999, 18),
            crearProducto("Cámara", "Cámara digital con lente profesional", 79999, 8),
            crearProducto("Smartwatch", "Reloj inteligente con GPS y monitoreo cardíaco", 19999, 22),
            crearProducto("Silla Gamer", "Silla ergonómica ajustable con soporte lumbar", 29999, 14),
            crearProducto("Microondas", "Horno microondas con múltiples funciones", 12999, 40),
            crearProducto("Refrigerador", "Frigorífico doble puerta con sistema No Frost", 119999, 5),
            crearProducto("Lavadora", "Lavadora automática con capacidad de 10kg", 59999, 7),
            crearProducto("Cafetera", "Cafetera express con vaporizador de leche", 14999, 35),
            crearProducto("Drone", "Drone con cámara 4K y estabilizador", 69999, 9),
            crearProducto("Bocina Bluetooth", "Altavoz portátil con sonido envolvente", 8999, 33),
            crearProducto("Videocámara", "Videocámara profesional con grabación en 4K", 99999, 6),
            crearProducto("TV LED", "Televisor inteligente de 55 pulgadas con HDR", 74999, 11),
            crearProducto("Batería Externa", "Batería de 20000mAh con carga rápida", 3999, 45),
            crearProducto("Disco Duro", "Disco duro externo de 2TB", 12999, 28),
            crearProducto("Memoria USB", "Pendrive de 128GB", 2999, 60),
            crearProducto("Router", "Router Wi-Fi 6 de alta velocidad", 19999, 16),
            crearProducto("Joystick", "Control inalámbrico para videojuegos", 7999, 20),
            crearProducto("Fuente de Poder", "Fuente de alimentación para PC de 750W", 8999, 17),
            crearProducto("SSD", "Unidad de almacenamiento SSD de 1TB", 14999, 32),
            crearProducto("Altavoces", "Par de bocinas estéreo con subwoofer", 13999, 23),
            crearProducto("Webcam", "Cámara web Full HD con micrófono integrado", 6999, 37),
            crearProducto("Procesador", "CPU Intel i7 de última generación", 34999, 9),
            crearProducto("Motherboard", "Placa base compatible con procesadores modernos", 19999, 13),
            crearProducto("Memoria RAM", "Módulo de RAM DDR4 de 16GB", 7999, 41),
            crearProducto("Fuente Solar", "Panel solar portátil con batería integrada", 24999, 4),
            crearProducto("Control Remoto", "Mando universal para TV y dispositivos", 2499, 50),
            crearProducto("Termostato", "Termostato digital programable", 9999, 22),
            crearProducto("Smart Lock", "Cerradura electrónica con huella digital", 19999, 6),
            crearProducto("Proyector", "Proyector LED con resolución Full HD", 29999, 12),
            crearProducto("Switch Ethernet", "Switch de red de 8 puertos", 5999, 38),
            crearProducto("Reloj Digital", "Reloj inteligente con pantalla AMOLED", 8999, 26),
            crearProducto("Luces LED", "Tiras LED RGB con control remoto", 3999, 55),
            crearProducto("Estabilizador", "Estabilizador de voltaje para dispositivos electrónicos", 15999, 10),
            crearProducto("Cargador Inalámbrico", "Base de carga inalámbrica rápida", 4999, 30),
            crearProducto("HDD Externo", "Disco duro portátil de 4TB", 17999, 15),
            crearProducto("Micrófono", "Micrófono profesional para grabación", 14999, 7),
            crearProducto("Altavoz Inteligente", "Asistente de voz con altavoz integrado", 12999, 20),
            crearProducto("Antena Wi-Fi", "Amplificador de señal inalámbrico", 7999, 33),
            crearProducto("Climatizador", "Aire acondicionado portátil con control remoto", 29999, 5),
            crearProducto("Raspberry Pi", "Kit de desarrollo con Raspberry Pi 4", 12999, 19),
            crearProducto("Capturadora", "Placa de captura de video en alta resolución", 19999, 8),
            crearProducto("Smart Plug", "Enchufe inteligente compatible con asistentes virtuales", 3999, 42),
            crearProducto("Timbre Inteligente", "Timbre con cámara y conexión a Wi-Fi", 14999, 10)
        );
        productoRepository.saveAll(productos);
    }

    private Producto crearProducto(String nombre, String desc, double precio, int stock) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(desc);
        p.setPrecio(precio);
        p.setStock(stock);
        return p;
    }

    private void cargarComentarios() {
        // Obtenemos los mapas de usuarios y productos para buscarlos por nombre
        Map<String, Usuario> usuarios = usuarioRepository.findAll().stream()
                .collect(Collectors.toMap(Usuario::getNombre, Function.identity()));
        
        Map<String, Producto> productos = productoRepository.findAll().stream()
                .collect(Collectors.toMap(Producto::getNombre, Function.identity()));
        
        // Formateador para las fechas (ej. 1/05/2025)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/MM/yyyy");

        // Comentarios
        List<Comentarios> comentarios = List.of(
            crearComentario(productos.get("Laptop"), usuarios.get("Juan Pérez"), "Excelente rendimiento; muy rápida. ¡Me encanta!", LocalDate.parse("01/05/2025", formatter)),
            crearComentario(productos.get("Smartphone"), usuarios.get("Ana Gómez"), "Buena cámara pero la batería dura poco.", LocalDate.parse("03/05/2025", formatter)),
            crearComentario(productos.get("Tablet"), usuarios.get("Carlos Ruiz"), "No me gustó; pantalla de baja calidad.", LocalDate.parse("05/05/2025", formatter)),
            crearComentario(productos.get("Auriculares"), usuarios.get("Sofía Martínez"), "Sonido aceptable pero el material parece frágil.", LocalDate.parse("06/05/2025", formatter)),
            crearComentario(productos.get("Teclado"), usuarios.get("Diego Fernández"), "Muy buen teclado mecánico; excelente respuesta.", LocalDate.parse("08/05/2025", formatter)),
            crearComentario(productos.get("Mouse"), usuarios.get("Ana Gómez"), "El sensor no es tan preciso como esperaba.", LocalDate.parse("10/05/2025", formatter)),
            crearComentario(productos.get("Monitor"), usuarios.get("Carlos Ruiz"), "Colores vibrantes y buena resolución. Muy satisfecho.", LocalDate.parse("12/05/2025", formatter)),
            crearComentario(productos.get("Impresora"), usuarios.get("Juan Pérez"), "Tarda mucho en imprimir; no me convence.", LocalDate.parse("13/05/2025", formatter)),
            crearComentario(productos.get("Cámara"), usuarios.get("Sofía Martínez"), "Increíble calidad de imagen; fotos súper nítidas.", LocalDate.parse("15/05/2025", formatter)),
            crearComentario(productos.get("Smartwatch"), usuarios.get("Diego Fernández"), "Buena batería; pero la pantalla no es muy brillante.", LocalDate.parse("18/05/2025", formatter)),
            crearComentario(productos.get("Silla Gamer"), usuarios.get("Lucía Rodríguez"), "Comodidad espectacular; perfecto para largas sesiones de juego.", LocalDate.parse("20/05/2025", formatter)),
            crearComentario(productos.get("Microondas"), usuarios.get("Andrés Ramírez"), "Calienta bien pero hace mucho ruido.", LocalDate.parse("22/05/2025", formatter)),
            crearComentario(productos.get("Refrigerador"), usuarios.get("María García"), "Espacioso y enfría rápido; muy recomendado.", LocalDate.parse("24/05/2025", formatter)),
            crearComentario(productos.get("Lavadora"), usuarios.get("Javier Martínez"), "Lava bien pero el ciclo es muy largo.", LocalDate.parse("26/05/2025", formatter)),
            crearComentario(productos.get("Cafetera"), usuarios.get("Carolina López"), "Hace café delicioso; fácil de usar.", LocalDate.parse("28/05/2025", formatter)),
            crearComentario(productos.get("Drone"), usuarios.get("Daniel Castro"), "Muy divertido pero la batería dura poco.", LocalDate.parse("30/05/2025", formatter)),
            crearComentario(productos.get("Bocina Bluetooth"), usuarios.get("Paola Herrera"), "Sonido potente y buena conexión Bluetooth.", LocalDate.parse("01/06/2025", formatter)),
            crearComentario(productos.get("Videocámara"), usuarios.get("Esteban Rojas"), "Perfecta para grabaciones profesionales.", LocalDate.parse("03/06/2025", formatter)),
            crearComentario(productos.get("TV LED"), usuarios.get("Fernanda Sánchez"), "Imagen excelente pero el sonido podría mejorar.", LocalDate.parse("05/06/2025", formatter)),
            crearComentario(productos.get("Batería Externa"), usuarios.get("Camilo Torres"), "Carga bien pero es un poco pesada.", LocalDate.parse("07/06/2025", formatter)),
            crearComentario(productos.get("Disco Duro"), usuarios.get("Gabriela Suárez"), "Gran capacidad de almacenamiento; funciona rápido.", LocalDate.parse("09/06/2025", formatter)),
            crearComentario(productos.get("Memoria USB"), usuarios.get("Raúl Espinosa"), "Buen tamaño pero la velocidad de transferencia es baja.", LocalDate.parse("11/06/2025", formatter)),
            crearComentario(productos.get("Router"), usuarios.get("Verónica Mendoza"), "Señal potente; cubre toda la casa.", LocalDate.parse("13/06/2025", formatter)),
            crearComentario(productos.get("Joystick"), usuarios.get("Fabio Jiménez"), "Comodo y resistente; ideal para gaming.", LocalDate.parse("15/06/2025", formatter)),
            crearComentario(productos.get("Fuente de Poder"), usuarios.get("Ricardo Vargas"), "Funciona bien pero los cables son muy cortos.", LocalDate.parse("17/06/2025", formatter)),
            crearComentario(productos.get("SSD"), usuarios.get("Silvia Gómez"), "Velocidad increíble; mi PC va mucho más rápido ahora.", LocalDate.parse("19/06/2025", formatter)),
            crearComentario(productos.get("Altavoces"), usuarios.get("Martín Aguilar"), "Sonido envolvente; muy buena compra.", LocalDate.parse("21/06/2025", formatter)),
            crearComentario(productos.get("Webcam"), usuarios.get("Valentina Pérez"), "Imagen clara pero el micrófono es deficiente.", LocalDate.parse("23/06/2025", formatter)),
            crearComentario(productos.get("Procesador"), usuarios.get("José Ramírez"), "Rendimiento impecable; ideal para gaming y diseño.", LocalDate.parse("25/06/2025", formatter)),
            crearComentario(productos.get("Motherboard"), usuarios.get("Natalia Correa"), "Buenas prestaciones pero la instalación fue complicada.", LocalDate.parse("27/06/2025", formatter)),
            crearComentario(productos.get("Memoria RAM"), usuarios.get("Julio Fernández"), "Expande muy bien el rendimiento del sistema.", LocalDate.parse("29/06/2025", formatter)),
            crearComentario(productos.get("Fuente Solar"), usuarios.get("Amanda Castro"), "Energía confiable pero la batería es pequeña.", LocalDate.parse("01/07/2025", formatter)),
            crearComentario(productos.get("Control Remoto"), usuarios.get("Pedro Duarte"), "Fácil de usar; reconoce muchos dispositivos.", LocalDate.parse("03/07/2025", formatter)),
            crearComentario(productos.get("Termostato"), usuarios.get("Isabela Medina"), "Regula bien la temperatura; intuitivo de usar.", LocalDate.parse("05/07/2025", formatter)),
            crearComentario(productos.get("Smart Lock"), usuarios.get("Oscar Rodríguez"), "Seguridad y tecnología en un solo dispositivo.", LocalDate.parse("07/07/2025", formatter)),
            crearComentario(productos.get("Proyector"), usuarios.get("Cristina Vargas"), "Imagen nítida pero requiere una sala oscura.", LocalDate.parse("09/07/2025", formatter)),
            crearComentario(productos.get("Switch Ethernet"), usuarios.get("Mario Hernández"), "Buena velocidad de conexión; estable.", LocalDate.parse("11/07/2025", formatter)),
            crearComentario(productos.get("Reloj Digital"), usuarios.get("Sofía Ramírez"), "Pantalla atractiva pero la batería dura poco.", LocalDate.parse("13/07/2025", formatter)),
            crearComentario(productos.get("Luces LED"), usuarios.get("Andrea Gutiérrez"), "Buenas opciones de colores; buen diseño.", LocalDate.parse("15/07/2025", formatter)),
            crearComentario(productos.get("Estabilizador"), usuarios.get("Pablo Medina"), "Protege bien contra variaciones de voltaje.", LocalDate.parse("17/07/2025", formatter)),
            crearComentario(productos.get("Cargador Inalámbrico"), usuarios.get("Patricia López"), "Carga rápido pero requiere posicionamiento preciso.", LocalDate.parse("19/07/2025", formatter)),
            crearComentario(productos.get("HDD Externo"), usuarios.get("Gonzalo Espinoza"), "Mucho espacio; resistente y confiable.", LocalDate.parse("21/07/2025", formatter)),
            crearComentario(productos.get("Micrófono"), usuarios.get("Elena Herrera"), "Calidad de sonido profesional; ideal para podcast.", LocalDate.parse("23/07/2025", formatter)),
            crearComentario(productos.get("Altavoz Inteligente"), usuarios.get("Diego Soto"), "Responde bien a comandos de voz; útil en casa.", LocalDate.parse("25/07/2025", formatter)),
            crearComentario(productos.get("Antena Wi-Fi"), usuarios.get("Miguel Rojas"), "Amplifica bien la señal pero el rango es limitado.", LocalDate.parse("27/07/2025", formatter)),
            crearComentario(productos.get("Climatizador"), usuarios.get("Estefanía Carrillo"), "Enfría rápido pero es algo ruidoso.", LocalDate.parse("29/07/2025", formatter)),
            crearComentario(productos.get("Raspberry Pi"), usuarios.get("Manuel Vargas"), "Perfecto para proyectos electrónicos y programación.", LocalDate.parse("31/07/2025", formatter)),
            crearComentario(productos.get("Capturadora"), usuarios.get("Luisa Mejía"), "Ideal para streaming y grabaciones en alta calidad.", LocalDate.parse("02/08/2025", formatter)),
            crearComentario(productos.get("Smart Plug"), usuarios.get("Victoria Torres"), "Muy práctico; fácil de conectar y configurar.", LocalDate.parse("04/08/2025", formatter)),
            crearComentario(productos.get("Timbre Inteligente"), usuarios.get("Federico Montoya"), "Buena cámara; útil para seguridad.", LocalDate.parse("06/08/2025", formatter))
        );

        // Filtramos cualquier posible nulo (si un usuario o producto no se encontró)
        List<Comentarios> comentariosValidos = comentarios.stream()
            .filter(Objects::nonNull)
            .collect(Collectors.toList());

        comentariosRepository.saveAll(comentariosValidos);
    }
    
    private Comentarios crearComentario(Producto p, Usuario u, String texto, LocalDate fecha) {
        // Si el producto o usuario no existe en el mapa, devolvemos null
        if (p == null || u == null) {
            System.err.println("Error al cargar comentario: No se pudo encontrar Producto o Usuario.");
            return null; 
        }
        Comentarios c = new Comentarios();
        c.setProducto(p);
        c.setUsuario(u);
        c.setComentario(texto);
        c.setFecha(fecha);
        return c;
    }
}