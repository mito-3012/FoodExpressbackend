package com.example.foodexpress.service;

import com.example.foodexpress.entity.DetalleCarrito;
import com.example.foodexpress.repository.DetalleCarritoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleCarritoService {

    private final DetalleCarritoRepository repo;

    public DetalleCarritoService(DetalleCarritoRepository repo) {
        this.repo = repo;
    }

    public List<DetalleCarrito> listar() {
        return repo.findAll();
    }

    public Optional<DetalleCarrito> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public DetalleCarrito guardar(DetalleCarrito detalle) {
        return repo.save(detalle);
    }

    public Optional<DetalleCarrito> actualizar(Long id, DetalleCarrito detalle) {
        if (!repo.existsById(id)) return Optional.empty();
        detalle.setIdDetalleCarrito(id);
        return Optional.of(repo.save(detalle));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}