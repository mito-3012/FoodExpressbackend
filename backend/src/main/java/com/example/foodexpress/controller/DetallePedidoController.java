package com.example.foodexpress.controller;
import com.example.foodexpress.entity.DetallePedido;
import com.example.foodexpress.repository.DetallePedidoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/detalle-pedidos")
@CrossOrigin(origins="http://localhost:5173")
public class DetallePedidoController {
 private final DetallePedidoRepository repository;
 public DetallePedidoController(DetallePedidoRepository repository) { this.repository = repository; }
 @GetMapping public List<DetallePedido> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public DetallePedido buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public DetallePedido crear(@RequestBody DetallePedido objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public DetallePedido actualizar(@PathVariable Long id, @RequestBody DetallePedido objeto) { objeto.setIdDetallePedido(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
