package com.biblioteca.service;

import java.util.List;

import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.PrestamoResponse;

public interface PrestamoService {

    PrestamoResponse crearPrestamo(PrestamoRequest request);

    PrestamoResponse registrarDevolucion(String id);

    PrestamoResponse consultarPrestamo(String id);

    List<PrestamoResponse> listarPrestamos();
}
