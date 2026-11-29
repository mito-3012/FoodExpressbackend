package com.example.foodexpress.service;

import com.example.foodexpress.entity.Producto;
import com.example.foodexpress.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public List<Producto> listar() {
        return repo.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Producto guardar(Producto producto) {
        return repo.save(producto);
    }

    public Optional<Producto> actualizar(Long id, Producto producto) {
        if (!repo.existsById(id)) return Optional.empty();
        producto.setIdProducto(id);
        return Optional.of(repo.save(producto));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}