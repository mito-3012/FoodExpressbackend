package com.example.foodexpress.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="productos")
public class Producto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idProducto;
 private String nombre;
 private String descripcion;
 private BigDecimal precio;
 private String imagen;
 private Boolean disponible = true;
 private Long idRestaurante;
 private Long idCategoria;
 public Producto() {} 
 public Long getIdProducto() { return idProducto; }
 public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }
 public String getNombre() { return nombre; }
 public void setNombre(String nombre) { this.nombre = nombre; }
 public String getDescripcion() { return descripcion; }
 public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
 public BigDecimal getPrecio() { return precio; }
 public void setPrecio(BigDecimal precio) { this.precio = precio; }
 public String getImagen() { return imagen; }
 public void setImagen(String imagen) { this.imagen = imagen; }
 public Boolean getDisponible() { return disponible; }
 public void setDisponible(Boolean disponible) { this.disponible = disponible; }
 public Long getIdRestaurante() { return idRestaurante; }
 public void setIdRestaurante(Long idRestaurante) { this.idRestaurante = idRestaurante; }
 public Long getIdCategoria() { return idCategoria; }
 public void setIdCategoria(Long idCategoria) { this.idCategoria = idCategoria; }
}
