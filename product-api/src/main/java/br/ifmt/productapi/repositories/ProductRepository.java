package br.ifmt.productapi.repositories;

import br.ifmt.productapi.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product p);
    Optional<Product> findById(String id);
    Optional<Product> findByIdentifier(String identifier);
    List<Product> findAll();
    void deleteById(String id);
}
