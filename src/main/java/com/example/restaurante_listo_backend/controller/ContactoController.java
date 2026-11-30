package com.example.restaurante_listo_backend.controller;

import com.example.restaurante_listo_backend.model.MensajeContacto;
import com.example.restaurante_listo_backend.repository.MensajeContactoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contacto")
public class ContactoController {

    private final MensajeContactoRepository contactoRepo;

    public ContactoController(MensajeContactoRepository contactoRepo) {
        this.contactoRepo = contactoRepo;
    }

    @PostMapping
    public ResponseEntity<MensajeContacto> enviar(@RequestBody MensajeContacto mensaje) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contactoRepo.save(mensaje));
    }

    @GetMapping
    public List<MensajeContacto> listar() {
        return contactoRepo.findAll();
    }
}