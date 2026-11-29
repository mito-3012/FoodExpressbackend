package com.example.foodexpress.repository;
import com.example.foodexpress.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> { }
