package br.com.api.producthub.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.api.producthub.model.Product;
import br.com.api.producthub.service.ProductService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
    
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAll() {

        List<Product> products = productService.findAll();

        logger.info("{}", products);

        return ResponseEntity.status(HttpStatus.OK).body(products);

    }

    @PostMapping
    public ResponseEntity<Product> save(@RequestBody Product product) {

        var newProduct = productService.save(product);

        logger.info("{}", newProduct);

        return ResponseEntity.status(HttpStatus.OK).body(newProduct);

    }
    
    

    
}
