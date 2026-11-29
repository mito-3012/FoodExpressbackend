package com.example.foodexpress.service;

import com.example.foodexpress.entity.Pago;
import com.example.foodexpress.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PagoService {

    private final PagoRepository repo;

    public PagoService(PagoRepository repo) {
        this.repo = repo;
    }

    public List<Pago> listar() {
        return repo.findAll();
    }

    public Optional<Pago> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Pago registrarPagoTarjeta(Pago pago) {
        if (pago.getMetodo() == null || !pago.getMetodo().toUpperCase().contains("TARJETA")) {
            throw new IllegalArgumentException("Solo se aceptan pagos con Tarjeta Débito o Crédito.");
        }
        if (pago.getUltimosDigitos() == null || pago.getUltimosDigitos().length() < 4) {
            throw new IllegalArgumentException("Datos de tarjeta incompletos.");
        }

        pago.setMetodo("TARJETA");
        pago.setEstado("APROBADO");
        pago.setFechaPago(LocalDateTime.now());
        return repo.save(pago);
    }

    public Optional<Pago> actualizar(Long id, Pago pago) {
        if (!repo.existsById(id)) return Optional.empty();
        pago.setIdPago(id);
        return Optional.of(repo.save(pago));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}