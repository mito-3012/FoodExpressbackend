package com.example.foodexpress.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name="pedidos")
public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idPedido;
 private LocalDateTime fechaPedido = LocalDateTime.now();
 private BigDecimal total;
 private String estado = "PENDIENTE";
 private Long idUsuario;
 private Long idDireccion;
 private Long idRestaurante;
 public Pedido() {} 
 public Long getIdPedido() { return idPedido; }
 public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }
 public LocalDateTime getFechaPedido() { return fechaPedido; }
 public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }
 public BigDecimal getTotal() { return total; }
 public void setTotal(BigDecimal total) { this.total = total; }
 public String getEstado() { return estado; }
 public void setEstado(String estado) { this.estado = estado; }
 public Long getIdUsuario() { return idUsuario; }
 public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
 public Long getIdDireccion() { return idDireccion; }
 public void setIdDireccion(Long idDireccion) { this.idDireccion = idDireccion; }
 public Long getIdRestaurante() { return idRestaurante; }
 public void setIdRestaurante(Long idRestaurante) { this.idRestaurante = idRestaurante; }
}
