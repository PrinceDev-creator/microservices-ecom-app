package net.princedev.inventoryservices;

import net.princedev.inventoryservices.config.InventoryConfigParams;
import net.princedev.inventoryservices.entities.Product;
import net.princedev.inventoryservices.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(InventoryConfigParams.class)
public class InventoryServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServicesApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository){
		return args -> {
			productRepository.save(Product.builder().name("Computer").price(34000).quantity(12).build());
			productRepository.save(Product.builder().name("Printer").price(1200).quantity(10).build());
			productRepository.save(Product.builder().name("Smartphone").price(11000).quantity(6).build());

		};
	}

}
