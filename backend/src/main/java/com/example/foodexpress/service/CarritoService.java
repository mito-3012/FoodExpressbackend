package com.example.foodexpress.service;

import com.example.foodexpress.entity.Carrito;
import com.example.foodexpress.repository.CarritoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarritoService {

    private final CarritoRepository repo;

    public CarritoService(CarritoRepository repo) {
        this.repo = repo;
    }

    public List<Carrito> listar() {
        return repo.findAll();
    }

    public Optional<Carrito> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Carrito guardar(Carrito carrito) {
        return repo.save(carrito);
    }

    public Optional<Carrito> actualizar(Long id, Carrito carrito) {
        if (!repo.existsById(id)) return Optional.empty();
        carrito.setIdCarrito(id);
        return Optional.of(repo.save(carrito));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}