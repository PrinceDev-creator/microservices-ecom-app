package net.princedev.billingservice;

import net.princedev.billingservice.entities.Bill;
import net.princedev.billingservice.entities.ProductItem;
import net.princedev.billingservice.feign.CustomerRestClient;
import net.princedev.billingservice.feign.ProductRestClient;
import net.princedev.billingservice.model.Customer;
import net.princedev.billingservice.model.Product;
import net.princedev.billingservice.repository.BillRepository;
import net.princedev.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(
            BillRepository billRepository,
            ProductItemRepository productItemRepository,
            CustomerRestClient customerRestClient,
            ProductRestClient productRestClient
    ){
        return args -> {
            Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
            Collection<Product> products = productRestClient.getAllProducts().getContent();

            customers.forEach(customer -> {
                Bill bill = Bill.builder()
                        .billingDate(new Date())
                        .customerId(customer.getId())
                        .build();
                billRepository.save(bill);

                products.forEach(product ->{
                    productItemRepository.save(
                            ProductItem.builder()
                                    .bill(bill)
                                    .productId(product.getId())
                                    .unitPrice(product.getPrice())
                                    .quantity(1 + new Random().nextInt(10))
                                    .build()
                    );

                });
            });
        };
    }
}
