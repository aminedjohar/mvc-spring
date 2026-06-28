package org.ayman.springmvc;

import org.ayman.springmvc.entities.Product;
import org.ayman.springmvc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

//@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
@SpringBootApplication
public class SpringMVCApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringMVCApplication.class, args);
    }
    @Bean
    public CommandLineRunner star(ProductRepository productRepository ){
        return args -> {
            productRepository.save(Product.builder()
                            .name("computer")
                            .price(5400)
                            .quantity(100)
                    .build());
            productRepository.save(Product.builder()
                            .name("phone")
                            .price(9000)
                            .quantity(50)
                    .build());
            productRepository.findAll().forEach(product ->
                    System.out.println(product.toString()));
        };
    }
}
