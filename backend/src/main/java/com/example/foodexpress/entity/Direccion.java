package com.example.foodexpress.entity;
import jakarta.persistence.*;

@Entity
@Table(name="direcciones")
public class Direccion {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long idDireccion;
 private String calle;
 private String numero;
 private String comuna;
 private String referencia;
 private Long idUsuario;
 public Direccion() {} 
 public Long getIdDireccion() { return idDireccion; }
 public void setIdDireccion(Long idDireccion) { this.idDireccion = idDireccion; }
 public String getCalle() { return calle; }
 public void setCalle(String calle) { this.calle = calle; }
 public String getNumero() { return numero; }
 public void setNumero(String numero) { this.numero = numero; }
 public String getComuna() { return comuna; }
 public void setComuna(String comuna) { this.comuna = comuna; }
 public String getReferencia() { return referencia; }
 public void setReferencia(String referencia) { this.referencia = referencia; }
 public Long getIdUsuario() { return idUsuario; }
 public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
}
