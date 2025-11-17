package com.example.arroyosecurity.model;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails {

    //Implementamos UserDetails para integrarlo directamente con Spring Security
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario; 

    private String nombre; 
    
    @Column(unique = true, nullable = false)
    private String correoElectronico; 

    @Column(nullable = false)
    private String contraseña; 

    private String direccion; 
    private String metodoDePago; 

  
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Para este taller, no se especifican roles, así que devolvemos una lista vacía.
        // En un proyecto real, aquí irían los roles (ej. "Administrador", "Invitado").
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return this.contraseña;
    }

    @Override
    public String getUsername() {
        // Usamos el correo como el "username" del usuario
        return this.correoElectronico;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}