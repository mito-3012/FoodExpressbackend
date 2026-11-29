package com.example.foodexpress.entity;
import jakarta.persistence.*;

@Entity
@Table(name="ingredientes")
public class Ingrediente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idIngrediente;
 private String nombre;
 private String descripcion;
 public Ingrediente() {} 
 public Long getIdIngrediente() { return idIngrediente; }
 public void setIdIngrediente(Long idIngrediente) { this.idIngrediente = idIngrediente; }
 public String getNombre() { return nombre; }
 public void setNombre(String nombre) { this.nombre = nombre; }
 public String getDescripcion() { return descripcion; }
 public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
