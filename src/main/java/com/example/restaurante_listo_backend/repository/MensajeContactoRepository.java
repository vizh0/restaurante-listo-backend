package com.example.restaurante_listo_backend.repository;

import com.example.restaurante_listo_backend.model.MensajeContacto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MensajeContactoRepository extends JpaRepository<MensajeContacto, Long> {
}