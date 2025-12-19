package com.example.demo;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner initProducts(ProductRepository productRepository) {
		return args -> {
			if (productRepository.count() == 0) {
				// FR001 - Manzanas Fuji
				productRepository.save(new Product(
						null,
						"FR001",
						"Manzanas Fuji",
						1200,
						150,
						"kilo",
						"Manzanas Fuji crujientes y dulces, cultivadas en el Valle del Maule.",
						"Frutas Frescas"
				));
				// FR002 - Naranjas Valencia
				productRepository.save(new Product(
						null,
						"FR002",
						"Naranjas Valencia",
						1000,
						200,
						"kilo",
						"Jugosas y ricas en vitamina C, ideales para zumos frescos.",
						"Frutas Frescas"
				));
				// FR003 - Plátanos Cavendish
				productRepository.save(new Product(
						null,
						"FR003",
						"Plátanos Cavendish",
						800,
						250,
						"kilo",
						"Plátanos maduros y dulces, perfectos para desayuno o snack.",
						"Frutas Frescas"
				));
				// VR001 - Zanahorias Orgánicas
				productRepository.save(new Product(
						null,
						"VR001",
						"Zanahorias Orgánicas",
						900,
						100,
						"kilo",
						"Zanahorias crujientes cultivadas sin pesticidas en la Región de O'Higgins.",
						"Verduras Orgánicas"
				));
				// VR002 - Espinacas Frescas
				productRepository.save(new Product(
						null,
						"VR002",
						"Espinacas Frescas",
						700,
						80,
						"bolsa 500g",
						"Espinacas frescas y nutritivas, cultivadas bajo prácticas orgánicas.",
						"Verduras Orgánicas"
				));
				// VR003 - Pimientos Tricolores
				productRepository.save(new Product(
						null,
						"VR003",
						"Pimientos Tricolores",
						1500,
						120,
						"kilo",
						"Pimientos rojos, amarillos y verdes, ideales para salteados y platos coloridos.",
						"Verduras Orgánicas"
				));
				// PO001 - Miel Orgánica
				productRepository.save(new Product(
						null,
						"PO001",
						"Miel Orgánica",
						5000,
						50,
						"frasco 500g",
						"Miel pura y orgánica producida por apicultores locales.",
						"Productos Orgánicos"
				));
				// PO003 - Quinua Orgánica
				productRepository.save(new Product(
						null,
						"PO003",
						"Quinua Orgánica",
						3000,
						60,
						"kilo",
						"Quinua orgánica, alta en proteína y perfecta para acompañar tus platos.",
						"Productos Orgánicos"
				));
				// PL001 - Leche Entera
				productRepository.save(new Product(
						null,
						"PL001",
						"Leche Entera",
						1200,
						90,
						"litro",
						"Leche entera fresca de productores locales.",
						"Productos Lácteos"
				));
			}
		};
	}
}
