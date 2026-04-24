package br.com.api.producthub.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.api.producthub.model.Product;
import br.com.api.producthub.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
    
    private final ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product save(Product product) {
    
        return productRepository.save(product);

    }

}
