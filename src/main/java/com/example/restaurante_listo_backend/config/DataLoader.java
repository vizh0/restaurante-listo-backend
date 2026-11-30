package com.example.restaurante_listo_backend.config;

import com.example.restaurante_listo_backend.model.*;
import com.example.restaurante_listo_backend.repository.CategoriaRepository;
import com.example.restaurante_listo_backend.repository.ProductoRepository;
import com.example.restaurante_listo_backend.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoriaRepository categoriaRepo;
    private final ProductoRepository productoRepo;
    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(CategoriaRepository categoriaRepo, ProductoRepository productoRepo,
                      UsuarioRepository usuarioRepo, PasswordEncoder passwordEncoder) {
        this.categoriaRepo = categoriaRepo;
        this.productoRepo = productoRepo;
        this.usuarioRepo = usuarioRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepo.count() == 0) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setEmail("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setRol(Rol.ADMIN);
            usuarioRepo.save(admin);

            Usuario vendedor = new Usuario();
            vendedor.setNombre("Vendedor");
            vendedor.setEmail("vendedor@gmail.com");
            vendedor.setPassword(passwordEncoder.encode("123456"));
            vendedor.setRol(Rol.VENDEDOR);
            usuarioRepo.save(vendedor);

            Usuario cliente = new Usuario();
            cliente.setNombre("Cliente");
            cliente.setEmail("cliente@gmail.com");
            cliente.setPassword(passwordEncoder.encode("123456"));
            cliente.setRol(Rol.CLIENTE);
            usuarioRepo.save(cliente);
        }

        if (categoriaRepo.count() == 0) {
            Categoria china = categoriaRepo.save(new Categoria("Comida China"));
            Categoria chilena = categoriaRepo.save(new Categoria("Comida Chilena"));
            Categoria italiana = categoriaRepo.save(new Categoria("Comida Italiana"));
            Categoria peruana = categoriaRepo.save(new Categoria("Comida Peruana"));

            crearProducto("Arroz frito", 15000, 25, china);
            crearProducto("Pollo agridulce", 13000, 20, china);
            crearProducto("Rollitos primavera", 11000, 30, china);
            crearProducto("Cazuela", 15000, 15, chilena);
            crearProducto("Anticuchos", 13000, 18, chilena);
            crearProducto("Empanada", 11000, 40, chilena);
            crearProducto("Pizza", 15000, 12, italiana);
            crearProducto("Ceviche", 15000, 10, peruana);
        }
    }

    private void crearProducto(String nombre, int precio, int stock, Categoria categoria) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setCategoria(categoria);
        productoRepo.save(p);
    }
}