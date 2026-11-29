package com.example.foodexpress.entity;
import jakarta.persistence.*;

@Entity
@Table(name="producto_ingredientes")
public class ProductoIngrediente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idProductoIngrediente;
 private Long idProducto;
 private Long idIngrediente;
 public ProductoIngrediente() {} 
 public Long getIdProductoIngrediente() { return idProductoIngrediente; }
 public void setIdProductoIngrediente(Long idProductoIngrediente) { this.idProductoIngrediente = idProductoIngrediente; }
 public Long getIdProducto() { return idProducto; }
 public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }
 public Long getIdIngrediente() { return idIngrediente; }
 public void setIdIngrediente(Long idIngrediente) { this.idIngrediente = idIngrediente; }
}
