package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Usuario;
import com.example.foodexpress.security.JwtUtil;
import com.example.foodexpress.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

 private final UsuarioService service;
 private final JwtUtil jwtUtil;
 private final PasswordEncoder passwordEncoder;

 public UsuarioController(UsuarioService service, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
  this.service = service;
  this.jwtUtil = jwtUtil;
  this.passwordEncoder = passwordEncoder;
 }

 @GetMapping
 public List<Usuario> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Usuario> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping("/login")
 public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
  String correo = credenciales.get("correo");
  String password = credenciales.get("password");

  Usuario usuario = service.listar().stream()
          .filter(u -> u.getCorreo() != null && u.getCorreo().equalsIgnoreCase(correo))
          .findFirst()
          .orElse(null);

  if (usuario != null && passwordEncoder.matches(password, usuario.getPassword())) {
   String rol = (usuario.getRol() != null && !usuario.getRol().isBlank()) ? usuario.getRol() : "CLIENTE";
   String token = jwtUtil.generateToken(usuario.getCorreo(), rol);
   return ResponseEntity.ok(Map.of(
           "token", token,
           "usuario", usuario
   ));
  }

  return ResponseEntity.status(401).body(Map.of("mensaje", "Correo o contraseña incorrectos"));
 }

 @PostMapping({"/registro", ""})
 public ResponseEntity<?> crear(@RequestBody Usuario usuario) {
  boolean existe = service.listar().stream()
          .anyMatch(u -> u.getCorreo() != null && u.getCorreo().equalsIgnoreCase(usuario.getCorreo()));

  if (existe) {
   return ResponseEntity.badRequest().body(Map.of("mensaje", "El correo ya está registrado"));
  }

  if (usuario.getRol() == null || usuario.getRol().isBlank()) {
   usuario.setRol("CLIENTE");
  }
  usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

  Usuario guardado = service.guardar(usuario);
  String token = jwtUtil.generateToken(guardado.getCorreo(), guardado.getRol());

  return ResponseEntity.ok(Map.of(
          "token", token,
          "usuario", guardado
  ));
 }

 @PutMapping("/{id}")
 public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
  if (usuario.getPassword() != null && !usuario.getPassword().isBlank() && !usuario.getPassword().startsWith("$2a$")) {
   usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
  }
  return service.actualizar(id, usuario)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}