package com.example.foodexpress.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name="pagos")
public class Pago {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idPago;
 private String metodoPago;
 private BigDecimal monto;
 private LocalDateTime fechaPago = LocalDateTime.now();
 private String estado = "PENDIENTE";
 private Long idPedido;
 public Pago() {} 
 public Long getIdPago() { return idPago; }
 public void setIdPago(Long idPago) { this.idPago = idPago; }
 public String getMetodoPago() { return metodoPago; }
 public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
 public BigDecimal getMonto() { return monto; }
 public void setMonto(BigDecimal monto) { this.monto = monto; }
 public LocalDateTime getFechaPago() { return fechaPago; }
 public void setFechaPago(LocalDateTime fechaPago) { this.fechaPago = fechaPago; }
 public String getEstado() { return estado; }
 public void setEstado(String estado) { this.estado = estado; }
 public Long getIdPedido() { return idPedido; }
 public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }
}
