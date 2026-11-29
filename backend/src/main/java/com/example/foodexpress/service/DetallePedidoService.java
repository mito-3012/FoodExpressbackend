package com.example.foodexpress.service;

import com.example.foodexpress.entity.DetallePedido;
import com.example.foodexpress.repository.DetallePedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository repo;

    public DetallePedidoService(DetallePedidoRepository repo) {
        this.repo = repo;
    }

    public List<DetallePedido> listar() {
        return repo.findAll();
    }

    public Optional<DetallePedido> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public DetallePedido guardar(DetallePedido detalle) {
        return repo.save(detalle);
    }

    public Optional<DetallePedido> actualizar(Long id, DetallePedido detalle) {
        if (!repo.existsById(id)) return Optional.empty();
        detalle.setIdDetallePedido(id);
        return Optional.of(repo.save(detalle));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}