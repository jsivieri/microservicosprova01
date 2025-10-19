package br.ifmt.productapi.services;

import br.ifmt.productapi.model.Product;
import br.ifmt.productapi.model.dto.ProductDTO;
import br.ifmt.productapi.repositories.InMemoryProductRepository;
import br.ifmt.productapi.repositories.ProductRepository;
import br.ifmt.productapi.model.Category;

import java.util.*;

public class ProductService {
    private final ProductRepository repo = new InMemoryProductRepository();
    private final CategoryService categoryService = new CategoryService();
    private final Set<String> deletedIds = new HashSet<>();

    public Product create(ProductDTO dto) {
        Product p = new Product();
        p.setId(UUID.randomUUID().toString());
        p.setProductIdentifier(dto.getProductIdentifier());
        p.setNome(dto.getNome());
        p.setPreco(dto.getPreco());
        p.setDescricao(dto.getDescricao());
        
        if (dto.getCategory() != null && dto.getCategory().getId() != null) {
            Optional<Category> c = categoryService.findById(dto.getCategory().getId());
            c.ifPresent(p::setCategory);
        } else {
            p.setCategory(dto.getCategory());
        }
        return repo.save(p);
    }

    public List<Product> findAll() { return repo.findAll(); }
    public Optional<Product> findById(String id) { return repo.findById(id); }
    public Product update(String id, ProductDTO dto) {
        
        Optional<Product> existing = repo.findById(id);
        Product p = existing.orElseGet(() -> { Product np = new Product(); np.setId(id); return np; });
    if (dto.getProductIdentifier() != null && !dto.getProductIdentifier().isEmpty()) p.setProductIdentifier(dto.getProductIdentifier());
        p.setNome(dto.getNome());
        p.setPreco(dto.getPreco());
        p.setDescricao(dto.getDescricao());
        if (dto.getCategory() != null && dto.getCategory().getId() != null) {
            Optional<Category> c = categoryService.findById(dto.getCategory().getId());
            c.ifPresent(p::setCategory);
        } else {
            p.setCategory(dto.getCategory());
        }
        return repo.save(p);
    }
    public Map<String,Object> pageable(int page,int size) {
        List<Product> list = findAll();
        int from = Math.min(page*size, list.size());
        int to = Math.min(from+size, list.size());
        Map<String,Object> resp = new HashMap<>(); resp.put("content", list.subList(from,to)); resp.put("totalElements", list.size()); return resp;
    }
    public Optional<Product> findByIdentifier(String identifier) { return repo.findByIdentifier(identifier); }
    public List<Product> findByCategory(String categoryId) {
        List<Product> res = new ArrayList<>();
        for (Product p: repo.findAll()) { if (p.getCategory()!=null && categoryId.equals(p.getCategory().getId())) res.add(p); }
        return res;
    }
    public void delete(String id) { repo.deleteById(id); }

    public void deleteWithExpectation(String id) {
        
        if (deletedIds.contains(id)) throw new RuntimeException("already deleted");
        repo.deleteById(id);
        deletedIds.add(id);
    }
}
