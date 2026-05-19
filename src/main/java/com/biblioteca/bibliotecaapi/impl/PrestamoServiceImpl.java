package com.biblioteca.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.PrestamoResponse;
import com.biblioteca.model.Ejemplar;
import com.biblioteca.model.Prestamo;
import com.biblioteca.repository.EjemplarRepository;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.service.PrestamoService;

@Service
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final EjemplarRepository ejemplarRepository;

    public PrestamoServiceImpl(PrestamoRepository prestamoRepository,
                               EjemplarRepository ejemplarRepository) {
        this.prestamoRepository = prestamoRepository;
        this.ejemplarRepository = ejemplarRepository;
    }

    @Override
    public PrestamoResponse crearPrestamo(PrestamoRequest request) {
        // 1. Buscar el ejemplar y verificar que esté DISPONIBLE
        Ejemplar ejemplar = ejemplarRepository.findById(request.getEjemplarId())
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado con id: " + request.getEjemplarId()));

        if (!"DISPONIBLE".equals(ejemplar.getEstado())) {
            throw new RuntimeException("El ejemplar no está disponible para préstamo. Estado actual: " + ejemplar.getEstado());
        }

        // 2. Cambiar el estado del ejemplar a PRESTADO
        ejemplar.setEstado("PRESTADO");
        ejemplarRepository.save(ejemplar);

        // 3. Crear el préstamo
        Prestamo prestamo = new Prestamo();
        prestamo.setUsuarioId(request.getUsuarioId());
        prestamo.setEjemplarId(request.getEjemplarId());
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucionEsperada(request.getFechaDevolucionEsperada());
        prestamo.setEstado("ACTIVO");

        Prestamo prestamoGuardado = prestamoRepository.save(prestamo);
        return mapToResponse(prestamoGuardado);
    }

    @Override
    public PrestamoResponse registrarDevolucion(String id) {
        // 1. Buscar el préstamo
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + id));

        if ("DEVUELTO".equals(prestamo.getEstado())) {
            throw new RuntimeException("Este préstamo ya fue devuelto");
        }

        // 2. Cambiar el estado del ejemplar a DISPONIBLE
        Ejemplar ejemplar = ejemplarRepository.findById(prestamo.getEjemplarId())
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado con id: " + prestamo.getEjemplarId()));

        ejemplar.setEstado("DISPONIBLE");
        ejemplarRepository.save(ejemplar);

        // 3. Marcar el préstamo como DEVUELTO
        prestamo.setEstado("DEVUELTO");
        Prestamo prestamoActualizado = prestamoRepository.save(prestamo);

        return mapToResponse(prestamoActualizado);
    }

    @Override
    public PrestamoResponse consultarPrestamo(String id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + id));
        return mapToResponse(prestamo);
    }

    @Override
    public List<PrestamoResponse> listarPrestamos() {
        return prestamoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private PrestamoResponse mapToResponse(Prestamo prestamo) {
        return new PrestamoResponse(
                prestamo.getId(),
                prestamo.getUsuarioId(),
                prestamo.getEjemplarId(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaDevolucionEsperada(),
                prestamo.getEstado()
        );
    }
}
