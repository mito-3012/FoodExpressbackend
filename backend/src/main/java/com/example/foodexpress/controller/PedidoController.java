package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Pedido;
import com.example.foodexpress.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins="http://localhost:5173")
public class PedidoController {
 private final PedidoRepository repository;
 public PedidoController(PedidoRepository repository) { this.repository = repository; }
 @GetMapping public List<Pedido> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Pedido buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Pedido crear(@RequestBody Pedido objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Pedido actualizar(@PathVariable Long id, @RequestBody Pedido objeto) { objeto.setIdPedido(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
