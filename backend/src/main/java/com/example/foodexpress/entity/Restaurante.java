package com.example.foodexpress.entity;
import jakarta.persistence.*;

@Entity
@Table(name="restaurantes")
public class Restaurante {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idRestaurante;
 private String nombre;
 private String descripcion;
 private String direccion;
 private String telefono;
 private String imagen;
 private Boolean estado = true;
 public Restaurante() {} 
 public Long getIdRestaurante() { return idRestaurante; }
 public void setIdRestaurante(Long idRestaurante) { this.idRestaurante = idRestaurante; }
 public String getNombre() { return nombre; }
 public void setNombre(String nombre) { this.nombre = nombre; }
 public String getDescripcion() { return descripcion; }
 public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
 public String getDireccion() { return direccion; }
 public void setDireccion(String direccion) { this.direccion = direccion; }
 public String getTelefono() { return telefono; }
 public void setTelefono(String telefono) { this.telefono = telefono; }
 public String getImagen() { return imagen; }
 public void setImagen(String imagen) { this.imagen = imagen; }
 public Boolean getEstado() { return estado; }
 public void setEstado(Boolean estado) { this.estado = estado; }
}
