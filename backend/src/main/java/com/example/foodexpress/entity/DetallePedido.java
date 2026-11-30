package com.example.foodexpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_pedidos")
public class DetallePedido {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long idDetallePedido;

 private Integer cantidad;
 private BigDecimal precioUnitario;
 private BigDecimal subtotal;
 private Long idPedido;
 private Long idProducto;

 @Column(name = "nombre_restaurante", length = 150)
 private String nombreRestaurante;

 public DetallePedido() {}

 public Long getIdDetallePedido() { return idDetallePedido; }
 public void setIdDetallePedido(Long idDetallePedido) { this.idDetallePedido = idDetallePedido; }

 public Integer getCantidad() { return cantidad; }
 public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

 public BigDecimal getPrecioUnitario() { return precioUnitario; }
 public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }

 public BigDecimal getSubtotal() { return subtotal; }
 public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

 public Long getIdPedido() { return idPedido; }
 public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }

 public Long getIdProducto() { return idProducto; }
 public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }

 public String getNombreRestaurante() { return nombreRestaurante; }
 public void setNombreRestaurante(String nombreRestaurante) { this.nombreRestaurante = nombreRestaurante; }
}