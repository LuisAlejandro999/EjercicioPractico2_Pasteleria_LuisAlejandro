package com.tuapellido.pasteleria.repository;
import org.springframework.data.jpa.repository.*; import org.springframework.stereotype.Repository; import java.util.*; import com.tuapellido.pasteleria.domain.Usuario;
@Repository public interface UsuarioRepository extends JpaRepository<Usuario,Integer> { Optional<Usuario> findByUsername(String username); Optional<Usuario> findByTokenActivacion(String token); }
