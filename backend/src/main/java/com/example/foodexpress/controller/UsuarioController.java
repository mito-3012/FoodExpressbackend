package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Usuario;
import com.example.foodexpress.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins="http://localhost:5173")
public class UsuarioController {
 private final UsuarioRepository repository;
 public UsuarioController(UsuarioRepository repository) { this.repository = repository; }
 @GetMapping public List<Usuario> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Usuario buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Usuario crear(@RequestBody Usuario objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Usuario actualizar(@PathVariable Long id, @RequestBody Usuario objeto) { objeto.setIdUsuario(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
