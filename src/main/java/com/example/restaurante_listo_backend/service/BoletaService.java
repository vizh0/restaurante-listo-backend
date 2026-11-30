package com.example.restaurante_listo_backend.service;

import com.example.restaurante_listo_backend.dto.CompraRequest;
import com.example.restaurante_listo_backend.model.*;
import com.example.restaurante_listo_backend.repository.BoletaRepository;
import com.example.restaurante_listo_backend.repository.ProductoRepository;
import com.example.restaurante_listo_backend.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoletaService {

    private final BoletaRepository boletaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public BoletaService(BoletaRepository boletaRepository, ProductoRepository productoRepository, UsuarioRepository usuarioRepository) {
        this.boletaRepository = boletaRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Boleta> listarTodas() {
        return boletaRepository.findAll();
    }

    public Boleta obtenerPorId(Long id) {
        return boletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Boleta no encontrada con ID: " + id));
    }

    @Transactional
    public Boleta generarCompra(String emailUsuario, CompraRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Boleta boleta = new Boleta();
        boleta.setUsuario(usuario);
        boleta.setDireccionEntrega(request.getDireccionEntrega());
        boleta.setIndicaciones(request.getIndicaciones());

        int totalCalculado = 0;

        for (CompraRequest.ItemCompra item : request.getItems()) {
            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no existe: " + item.getProductoId()));

            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + producto.getNombre());
            }

            // Descontar stock
            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            DetalleBoleta detalle = new DetalleBoleta();
            detalle.setBoleta(boleta);
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            int subtotal = producto.getPrecio() * item.getCantidad();
            detalle.setSubtotal(subtotal);

            boleta.getDetalles().add(detalle);
            totalCalculado += subtotal;
        }

        boleta.setTotal(totalCalculado);
        return boletaRepository.save(boleta);
    }
}