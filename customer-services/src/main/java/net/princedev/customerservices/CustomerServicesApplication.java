package net.princedev.customerservices;

import net.princedev.customerservices.config.CustomerConfigParams;
import net.princedev.customerservices.entities.Customer;
import net.princedev.customerservices.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServicesApplication.class, args);
	}

	@Bean
	CommandLineRunner start (CustomerRepository customerRepository){
		return args -> {
			customerRepository.save(Customer.builder()
					.name("Mohamed").email("med@gmail.com").build());
			customerRepository.save(Customer.builder()
					.name("Imane").email("imane@gmail.com").build());
			customerRepository.save(Customer.builder()
					.name("Yassine").email("yassine@gmail.com").build());

			};
		};
}

