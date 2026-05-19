package com.biblioteca.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.PrestamoResponse;
import com.biblioteca.service.PrestamoService;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    // ─────────────────────────────────────────────
    // POST /api/prestamos
    // Crear un nuevo préstamo (verifica disponibilidad del ejemplar)
    // ─────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<PrestamoResponse> crearPrestamo(@RequestBody PrestamoRequest request) {
        PrestamoResponse response = prestamoService.crearPrestamo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ─────────────────────────────────────────────
    // PUT /api/prestamos/{id}/devolucion
    // Registrar la devolución de un préstamo
    // ─────────────────────────────────────────────
    @PutMapping("/{id}/devolucion")
    public ResponseEntity<PrestamoResponse> registrarDevolucion(@PathVariable String id) {
        PrestamoResponse response = prestamoService.registrarDevolucion(id);
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────────
    // GET /api/prestamos/{id}
    // Consultar un préstamo por su ID
    // ─────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponse> consultarPrestamo(@PathVariable String id) {
        PrestamoResponse response = prestamoService.consultarPrestamo(id);
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────────
    // GET /api/prestamos
    // Listar todos los préstamos
    // ─────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<PrestamoResponse>> listarPrestamos() {
        List<PrestamoResponse> prestamos = prestamoService.listarPrestamos();
        return ResponseEntity.ok(prestamos);
    }
}
