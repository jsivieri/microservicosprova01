package br.ifmt.productapi.repositories;

import br.ifmt.productapi.model.Category;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCategoryRepository implements CategoryRepository {
    private static final Map<String, Category> store = new ConcurrentHashMap<>();

    @Override
    public Category save(Category c) {
        store.put(c.getId(), c);
        return c;
    }

    @Override
    public Optional<Category> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Category> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public void deleteById(String id) { store.remove(id); }
}
