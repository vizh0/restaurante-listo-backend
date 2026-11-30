package com.example.restaurante_listo_backend.controller;

import com.example.restaurante_listo_backend.dto.CompraRequest;
import com.example.restaurante_listo_backend.model.Boleta;
import com.example.restaurante_listo_backend.service.BoletaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/boletas")
public class BoletaController {

    private final BoletaService boletaService;

    public BoletaController(BoletaService boletaService) {
        this.boletaService = boletaService;
    }

    @GetMapping
    public List<Boleta> listarTodas() {
        return boletaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Boleta> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(boletaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<?> crearCompra(@RequestBody CompraRequest request, Authentication authentication) {
        try {
            String email = authentication.getName();
            Boleta nuevaBoleta = boletaService.generarCompra(email, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaBoleta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}