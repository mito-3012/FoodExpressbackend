package com.example.foodexpress.repository;
import com.example.foodexpress.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoRepository extends JpaRepository<Producto, Long> { }
