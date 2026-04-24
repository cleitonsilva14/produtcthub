package br.com.api.producthub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.api.producthub.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
