package com.example.foodexpress.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="detalle_carritos")
public class DetalleCarrito {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idDetalleCarrito;
 private Integer cantidad;
 private BigDecimal precio;
 private Long idCarrito;
 private Long idProducto;
 public DetalleCarrito() {} 
 public Long getIdDetalleCarrito() { return idDetalleCarrito; }
 public void setIdDetalleCarrito(Long idDetalleCarrito) { this.idDetalleCarrito = idDetalleCarrito; }
 public Integer getCantidad() { return cantidad; }
 public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
 public BigDecimal getPrecio() { return precio; }
 public void setPrecio(BigDecimal precio) { this.precio = precio; }
 public Long getIdCarrito() { return idCarrito; }
 public void setIdCarrito(Long idCarrito) { this.idCarrito = idCarrito; }
 public Long getIdProducto() { return idProducto; }
 public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }
}
