package com.example.restaurante_listo_backend.repository;

import com.example.restaurante_listo_backend.model.DetalleBoleta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleBoletaRepository extends JpaRepository<DetalleBoleta, Long> {
}