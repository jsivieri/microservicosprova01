package br.ifmt.productapi.repositories;

import br.ifmt.productapi.model.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    Category save(Category c);
    Optional<Category> findById(String id);
    List<Category> findAll();
    void deleteById(String id);
}
