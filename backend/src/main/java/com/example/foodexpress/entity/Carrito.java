package com.example.foodexpress.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="carritos")
public class Carrito {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idCarrito;
 private LocalDateTime fechaCreacion = LocalDateTime.now();
 private Long idUsuario;
 public Carrito() {} 
 public Long getIdCarrito() { return idCarrito; }
 public void setIdCarrito(Long idCarrito) { this.idCarrito = idCarrito; }
 public LocalDateTime getFechaCreacion() { return fechaCreacion; }
 public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
 public Long getIdUsuario() { return idUsuario; }
 public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
}
