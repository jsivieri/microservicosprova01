package br.ifmt.shoppingapi.repositories;

import br.ifmt.shoppingapi.model.Shop;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryShopRepository implements ShopRepository {
    private final Map<String, Shop> store = new ConcurrentHashMap<>();

    @Override
    public Shop save(Shop s) { store.put(s.getId(), s); return s; }

    @Override
    public Optional<Shop> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Shop> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public void deleteById(String id) { store.remove(id); }
}
