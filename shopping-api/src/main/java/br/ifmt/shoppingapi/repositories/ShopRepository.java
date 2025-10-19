package br.ifmt.shoppingapi.repositories;

import br.ifmt.shoppingapi.model.Shop;

import java.util.List;
import java.util.Optional;

public interface ShopRepository {
    Shop save(Shop s);
    Optional<Shop> findById(String id);
    List<Shop> findAll();
    void deleteById(String id);
}
