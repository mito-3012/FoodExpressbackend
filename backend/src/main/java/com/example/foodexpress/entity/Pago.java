package com.example.foodexpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pago")
public class Pago {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 @Column(name = "id_pago")
 private Long idPago;

 @Column(name = "id_pedido", nullable = false)
 private Long idPedido;

 @Column(nullable = false, length = 30)
 private String metodo = "TARJETA";

 @Column(name = "titular_tarjeta", length = 100)
 private String titularTarjeta;

 @Column(name = "ultimos_digitos", length = 4)
 private String ultimosDigitos;

 @Column(name = "tipo_tarjeta", length = 20)
 private String tipoTarjeta;

 @Column(nullable = false, length = 30)
 private String estado = "APROBADO";

 @Column(nullable = false, precision = 10, scale = 2)
 private BigDecimal monto;

 @Column(name = "fecha_pago", nullable = false)
 private LocalDateTime fechaPago = LocalDateTime.now();

 public Long getIdPago() { return idPago; }
 public void setIdPago(Long idPago) { this.idPago = idPago; }

 public Long getIdPedido() { return idPedido; }
 public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }

 public String getMetodo() { return metodo; }
 public void setMetodo(String metodo) { this.metodo = metodo; }

 public String getTitularTarjeta() { return titularTarjeta; }
 public void setTitularTarjeta(String titularTarjeta) { this.titularTarjeta = titularTarjeta; }

 public String getUltimosDigitos() { return ultimosDigitos; }
 public void setUltimosDigitos(String ultimosDigitos) { this.ultimosDigitos = ultimosDigitos; }

 public String getTipoTarjeta() { return tipoTarjeta; }
 public void setTipoTarjeta(String tipoTarjeta) { this.tipoTarjeta = tipoTarjeta; }

 public String getEstado() { return estado; }
 public void setEstado(String estado) { this.estado = estado; }

 public BigDecimal getMonto() { return monto; }
 public void setMonto(BigDecimal monto) { this.monto = monto; }

 public LocalDateTime getFechaPago() { return fechaPago; }
 public void setFechaPago(LocalDateTime fechaPago) { this.fechaPago = fechaPago; }
}