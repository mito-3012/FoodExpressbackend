package com.example.foodexpress.service;

import com.example.foodexpress.entity.DetalleCarrito;
import com.example.foodexpress.entity.DetallePedido;
import com.example.foodexpress.entity.Producto;
import com.example.foodexpress.entity.ProductoIngrediente;
import com.example.foodexpress.repository.DetalleCarritoRepository;
import com.example.foodexpress.repository.DetallePedidoRepository;
import com.example.foodexpress.repository.ProductoIngredienteRepository;
import com.example.foodexpress.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;
    private final ProductoIngredienteRepository productoIngredienteRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final DetalleCarritoRepository detalleCarritoRepository;

    public ProductoService(
            ProductoRepository repository,
            ProductoIngredienteRepository productoIngredienteRepository,
            DetallePedidoRepository detallePedidoRepository,
            DetalleCarritoRepository detalleCarritoRepository) {
        this.repository = repository;
        this.productoIngredienteRepository = productoIngredienteRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.detalleCarritoRepository = detalleCarritoRepository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Optional<Producto> actualizar(Long id, Producto producto) {
        return repository.findById(id).map(existente -> {
            producto.setIdProducto(id);
            return repository.save(producto);
        });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        List<ProductoIngrediente> ings = productoIngredienteRepository.findAll()
                .stream()
                .filter(pi -> id.equals(pi.getIdProducto()))
                .toList();
        productoIngredienteRepository.deleteAll(ings);

        List<DetalleCarrito> carritos = detalleCarritoRepository.findAll()
                .stream()
                .filter(dc -> id.equals(dc.getIdProducto()))
                .toList();
        detalleCarritoRepository.deleteAll(carritos);

        List<DetallePedido> detalles = detallePedidoRepository.findAll()
                .stream()
                .filter(dp -> id.equals(dp.getIdProducto()))
                .toList();
        for (DetallePedido dp : detalles) {
            dp.setIdProducto(null);
        }
        detallePedidoRepository.saveAll(detalles);

        repository.deleteById(id);
        return true;
    }
}