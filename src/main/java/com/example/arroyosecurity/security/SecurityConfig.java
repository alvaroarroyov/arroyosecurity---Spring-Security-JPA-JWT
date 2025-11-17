package com.example.arroyosecurity.security;

import com.example.arroyosecurity.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Define un Bean para el encriptador de contraseñas.
     * Usamos BCrypt.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); //
    }

    /**
     * Define un Bean para el UserDetailsService.
     * Este le dice a Spring Security cómo cargar un usuario desde la base de datos (JPA).
     */
    @Bean
    public UserDetailsService userDetailsService(UsuarioRepository usuarioRepository) { 
        return username -> usuarioRepository.findByCorreoElectronico(username) 
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con email: " + username));
    }

    /**
     * Define el AuthenticationManager Bean.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * Define la cadena de filtros de seguridad (SecurityFilterChain).
     * Aquí configuramos qué endpoints requieren autenticación.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Deshabilitamos CSRF porque es una API REST y usaremos POSTMAN 
            .csrf(csrf -> csrf.disable()) 
            
            .authorizeHttpRequests(auth -> auth
                // Endpoint i: Listar Productos -> no requiere seguridad 
                .requestMatchers(HttpMethod.GET, "/api/productos").permitAll() // 
                
                // Endpoint ii: Listar Comentarios -> no requiere seguridad 
                .requestMatchers(HttpMethod.GET, "/api/comentarios").permitAll() // 
                
                // Endpoint d: Crear Carrito -> requiere seguridad 
                .requestMatchers(HttpMethod.POST, "/api/carrito").authenticated() 
                
                // Endpoint e: Listar productos del carrito -> requiere seguridad 
                .requestMatchers(HttpMethod.GET, "/api/carrito/**").authenticated() 
                
                // Cualquier otra solicitud debe ser autenticada
                .anyRequest().authenticated()
            )
            // con formLogin crea automáticamente un endpoint /login
            .formLogin(withDefaults()) // [cite: 112]
            
            // También habilitamos HttpBasic para pruebas fáciles con POSTMAN
            .httpBasic(withDefaults());

        return http.build();
    }
}