package com.example.foodexpress.service;

import com.example.foodexpress.entity.Producto;
import com.example.foodexpress.entity.Restaurante;
import com.example.foodexpress.repository.ProductoRepository;
import com.example.foodexpress.repository.RestauranteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RestauranteService {

    private final RestauranteRepository repository;
    private final ProductoRepository productoRepository;
    private final ProductoService productoService;

    public RestauranteService(
            RestauranteRepository repository,
            ProductoRepository productoRepository,
            ProductoService productoService) {
        this.repository = repository;
        this.productoRepository = productoRepository;
        this.productoService = productoService;
    }

    public List<Restaurante> listar() {
        return repository.findAll();
    }

    public Optional<Restaurante> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Restaurante guardar(Restaurante restaurante) {
        return repository.save(restaurante);
    }

    public Optional<Restaurante> actualizar(Long id, Restaurante restaurante) {
        return repository.findById(id).map(existente -> {
            restaurante.setIdRestaurante(id);
            return repository.save(restaurante);
        });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        List<Producto> productosDelLocal = productoRepository.findAll()
                .stream()
                .filter(p -> id.equals(p.getIdRestaurante()))
                .toList();

        for (Producto p : productosDelLocal) {
            productoService.eliminar(p.getIdProducto());
        }

        repository.deleteById(id);
        return true;
    }
}