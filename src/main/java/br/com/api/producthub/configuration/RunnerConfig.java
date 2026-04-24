package br.com.api.producthub.configuration;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.api.producthub.enums.Regra;
import br.com.api.producthub.model.Product;
import br.com.api.producthub.model.Usuario;
import br.com.api.producthub.repository.UsuarioRepository;
import br.com.api.producthub.service.ProductService;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class RunnerConfig {
    
    private final PasswordEncoder passwordEncoder;

    RunnerConfig(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    CommandLineRunner init(ProductService service, UsuarioRepository usuarioRepository){

        /*
        return args -> {
            productRepository.save(new Product(null,11001L, "SSD Kingston 240GB", new BigDecimal((212.99))));
            productRepository.save(new Product(null, 11002L, "HD Seagate 1TB", new BigDecimal((289.90))));
            productRepository.save(new Product(null, 11003L, "Memória RAM Corsair 8GB DDR4", new BigDecimal(179.50)));
            productRepository.save(new Product(null, 11004L, "Placa de Vídeo NVIDIA GTX 1660", new BigDecimal(1499.00)));
            productRepository.save(new Product(null, 11000L, "Processador Intel Core i5 12400F", new BigDecimal(1129.99)));
        };*/

        return args -> {
            usuarioRepository.save(new Usuario(null, 2000L, "ti", passwordEncoder.encode("25"), Regra.TI, true));
            service.save(new Product(null,11001L, "SSD Kingston 240GB", new BigDecimal((212.99))));
        };


    }

}
