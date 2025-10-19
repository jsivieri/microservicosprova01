package br.ifmt.productapi.repositories;

import br.ifmt.productapi.model.Product;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryProductRepository implements ProductRepository {
    private static final Map<String, Product> store = new ConcurrentHashMap<>();

    @Override
    public Product save(Product p) { store.put(p.getId(), p); return p; }

    @Override
    public Optional<Product> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public Optional<Product> findByIdentifier(String identifier) {
        return store.values().stream().filter(p -> identifier.equals(p.getProductIdentifier())).findFirst();
    }

    @Override
    public List<Product> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public void deleteById(String id) { store.remove(id); }
}
