package com.example.foodexpress.config;

import com.example.foodexpress.entity.*;
import com.example.foodexpress.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            UsuarioRepository usuarioRepo,
            RestauranteRepository restauranteRepo,
            CategoriaRepository categoriaRepo,
            ProductoRepository productoRepo,
            IngredienteRepository ingredienteRepo,
            ProductoIngredienteRepository prodIngRepo,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (usuarioRepo.count() == 0) {
                Usuario admin = new Usuario();
                admin.setNombre("Admin");
                admin.setApellido("FoodExpress");
                admin.setCorreo("admin@foodexpress.cl");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setTelefono("+56911111111");
                admin.setRol("ADMIN");
                usuarioRepo.save(admin);

                Usuario cliente = new Usuario();
                cliente.setNombre("Juan");
                cliente.setApellido("Pérez");
                cliente.setCorreo("cliente@foodexpress.cl");
                cliente.setPassword(passwordEncoder.encode("cliente123"));
                cliente.setTelefono("+56922222222");
                cliente.setRol("CLIENTE");
                usuarioRepo.save(cliente);
            }

            if (restauranteRepo.count() == 0 && categoriaRepo.count() == 0 && productoRepo.count() == 0) {
                Restaurante rest = new Restaurante();
                rest.setNombre("FoodExpress Kitchen");
                rest.setDescripcion("Cocina central artesanal con envíos rápidos.");
                rest.setDireccion("Av. Principal 1234, Santiago");
                rest.setTelefono("+56223456789");
                rest.setImagen("https://images.unsplash.com/photo-1555396273-367ea4eb4db5?w=800");
                rest.setEstado(true);
                rest = restauranteRepo.save(rest);

                Categoria catHamb = new Categoria();
                catHamb.setNombre("Hamburguesas");
                catHamb.setDescripcion("Hamburguesas artesanales a la parrilla");
                catHamb.setImagen("https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=600");
                catHamb = categoriaRepo.save(catHamb);

                Categoria catPizza = new Categoria();
                catPizza.setNombre("Pizzas");
                catPizza.setDescripcion("Pizzas a la piedra con masa madre");
                catPizza.setImagen("https://images.unsplash.com/photo-1628840042765-356cda07504e?w=600");
                catPizza = categoriaRepo.save(catPizza);

                Categoria catBebida = new Categoria();
                catBebida.setNombre("Bebidas");
                catBebida.setDescripcion("Bebidas frías y jugos naturales");
                catBebida.setImagen("https://images.unsplash.com/photo-1581636625402-29b2a704ef13?w=600");
                catBebida = categoriaRepo.save(catBebida);

                Categoria catPostre = new Categoria();
                catPostre.setNombre("Postres");
                catPostre.setDescripcion("Dulces artesanales para cerrar tu pedido");
                catPostre.setImagen("https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=600");
                catPostre = categoriaRepo.save(catPostre);

                // 1. Hamburguesas
                Producto p1 = crearProd(productoRepo, "Hamburguesa Clásica Cheddar",
                        "Pan brioche tostado, carne de vacuno 180g a la parrilla, doble queso cheddar fundido, lechuga hidropónica, tomate fresco y salsa de la casa.",
                        new BigDecimal("6990"),
                        "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=800",
                        rest.getIdRestaurante(), catHamb.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p1.getIdProducto(),
                        List.of("Pan brioche", "Carne vacuno 180g", "Doble queso cheddar", "Lechuga fresca", "Tomate", "Salsa FoodExpress"));

                Producto p2 = crearProd(productoRepo, "Hamburguesa BBQ Bacon",
                        "Doble carne smash 100g, tocino ahumado crujiente, aros de cebolla, queso monterrey jack y salsa barbacoa artesanal.",
                        new BigDecimal("8490"),
                        "https://images.unsplash.com/photo-1594212699903-ec8a3eca50f5?w=800",
                        rest.getIdRestaurante(), catHamb.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p2.getIdProducto(),
                        List.of("Pan brioche", "Doble carne smash", "Tocino crujiente", "Queso Monterrey Jack", "Aros de cebolla", "Salsa BBQ"));

                // 2. Pizzas
                Producto p3 = crearProd(productoRepo, "Pizza Pepperoni Americana",
                        "Masa artesanal de fermentación lenta, salsa de tomates italianos, abundante queso mozzarella fundido y doble capa de pepperoni crujiente.",
                        new BigDecimal("10990"),
                        "https://images.unsplash.com/photo-1628840042765-356cda07504e?w=800",
                        rest.getIdRestaurante(), catPizza.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p3.getIdProducto(),
                        List.of("Masa madre artesanal", "Salsa pomodoro", "Queso mozzarella", "Pepperoni americano", "Orégano fresco"));

                Producto p4 = crearProd(productoRepo, "Pizza Napolitana Especial",
                        "Base de salsa pomodoro, queso mozzarella, rodajas de tomate natural, aceitunas negras, jamón pierna y toque de albahaca.",
                        new BigDecimal("9990"),
                        "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=800",
                        rest.getIdRestaurante(), catPizza.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p4.getIdProducto(),
                        List.of("Masa artesanal", "Salsa pomodoro", "Queso mozzarella", "Jamón pierna", "Tomate en rodajas", "Aceitunas negras", "Albahaca"));

                // 3. Bebidas
                Producto p5 = crearProd(productoRepo, "Bebida Cola Lata 350 ml",
                        "Bebida gaseosa sabor cola servida bien fría en lata de 350 ml.",
                        new BigDecimal("1690"),
                        "https://images.unsplash.com/photo-1581636625402-29b2a704ef13?w=800",
                        rest.getIdRestaurante(), catBebida.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p5.getIdProducto(),
                        List.of("Bebida gasificada 350ml", "Servida fría"));

                Producto p6 = crearProd(productoRepo, "Limonada Menta Jengibre 500 ml",
                        "Jugo natural recién exprimido de limones frescos con hojas de menta, toque de jengibre y hielo.",
                        new BigDecimal("2990"),
                        "https://images.unsplash.com/photo-1513558161293-cdaf765ed2fd?w=800",
                        rest.getIdRestaurante(), catBebida.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p6.getIdProducto(),
                        List.of("Limón natural", "Hojas de menta fresca", "Jengibre natural", "Agua filtrada", "Hielo"));

                // 4. Postres
                Producto p7 = crearProd(productoRepo, "Brownie Chocolate con Nueces",
                        "Bizcocho húmedo de chocolate bitter 70% cacao con trozos de nuez tostada y baño de ganache.",
                        new BigDecimal("3290"),
                        "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=800",
                        rest.getIdRestaurante(), catPostre.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p7.getIdProducto(),
                        List.of("Chocolate bitter 70%", "Nueces tostadas", "Mantequilla", "Cacao en polvo", "Ganache de chocolate"));

                Producto p8 = crearProd(productoRepo, "Cheesecake Frutos Rojos",
                        "Suave crema de queso sobre base crocante de galleta de vainilla, cubierto con salsa artesanal de frambuesas y arándanos.",
                        new BigDecimal("3890"),
                        "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?w=800",
                        rest.getIdRestaurante(), catPostre.getIdCategoria());
                vincularIngredientes(ingredienteRepo, prodIngRepo, p8.getIdProducto(),
                        List.of("Queso crema", "Base de galleta crocante", "Frambuesas", "Arándanos", "Salsa de frutos rojos"));
            }
        };
    }

    private Producto crearProd(ProductoRepository repo, String nombre, String desc, BigDecimal precio, String img, Long idRest, Long idCat) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(desc);
        p.setPrecio(precio);
        p.setImagen(img);
        p.setDisponible(true);
        p.setIdRestaurante(idRest);
        p.setIdCategoria(idCat);
        return repo.save(p);
    }

    private void vincularIngredientes(IngredienteRepository ingRepo, ProductoIngredienteRepository piRepo, Long idProducto, List<String> nombres) {
        for (String nom : nombres) {
            Ingrediente ing = new Ingrediente();
            ing.setNombre(nom);
            ing.setDescripcion("Ingrediente incluido en preparación");
            ing = ingRepo.save(ing);

            ProductoIngrediente pi = new ProductoIngrediente();
            pi.setIdProducto(idProducto);
            pi.setIdIngrediente(ing.getIdIngrediente());
            piRepo.save(pi);
        }
    }
}