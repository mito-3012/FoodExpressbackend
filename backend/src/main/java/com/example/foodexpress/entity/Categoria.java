package com.example.foodexpress.entity;
import jakarta.persistence.*;

@Entity
@Table(name="categorias")
public class Categoria {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idCategoria;
 private String nombre;
 private String descripcion;
 private String imagen;
 public Categoria() {} 
 public Long getIdCategoria() { return idCategoria; }
 public void setIdCategoria(Long idCategoria) { this.idCategoria = idCategoria; }
 public String getNombre() { return nombre; }
 public void setNombre(String nombre) { this.nombre = nombre; }
 public String getDescripcion() { return descripcion; }
 public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
 public String getImagen() { return imagen; }
 public void setImagen(String imagen) { this.imagen = imagen; }
}
