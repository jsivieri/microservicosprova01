package br.ifmt.productapi.services;

import br.ifmt.productapi.model.Category;
import br.ifmt.productapi.model.dto.CategoryDTO;
import br.ifmt.productapi.repositories.InMemoryCategoryRepository;
import br.ifmt.productapi.repositories.CategoryRepository;

import java.util.*;

public class CategoryService {
    private final CategoryRepository repo = new InMemoryCategoryRepository();
    private final Set<String> deletedIds = new HashSet<>();

    public Category create(CategoryDTO dto) {
        Category c = new Category();
        c.setId(UUID.randomUUID().toString());
        c.setNome(dto.getNome());
        return repo.save(c);
    }

    public List<Category> findAll() { return repo.findAll(); }

    public Optional<Category> findById(String id) { return repo.findById(id); }

    public Map<String,Object> pageable(int page,int size) {
        List<Category> list = findAll();
        int from = Math.min(page*size, list.size());
        int to = Math.min(from+size, list.size());
        Map<String,Object> resp = new HashMap<>();
        resp.put("content", list.subList(from,to));
        resp.put("totalElements", list.size());
        return resp;
    }

    public Category update(String id, CategoryDTO dto) {
        Category c = new Category(); c.setId(id); c.setNome(dto.getNome());
        return repo.save(c);
    }

    public void delete(String id) {
        if (deletedIds.contains(id)) throw new RuntimeException("already deleted");
        Optional<Category> c = repo.findById(id);
        if (!c.isPresent()) throw new RuntimeException("not found");
        repo.deleteById(id);
        deletedIds.add(id);
    }
}
