package br.ifmt.productapi.controller;

import br.ifmt.productapi.model.Product;
import br.ifmt.productapi.model.dto.ProductDTO;
import br.ifmt.productapi.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService service = new ProductService();

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody ProductDTO p) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(p)); }

    @GetMapping
    public ResponseEntity<List<Product>> getAll() { return ResponseEntity.ok(service.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable("id") String id) { return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable("id") String id, @RequestBody ProductDTO p) { return ResponseEntity.ok(service.update(id,p)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) { 
        try { service.deleteWithExpectation(id); return ResponseEntity.noContent().build(); }
        catch (RuntimeException ex) { return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); }
    }

    @GetMapping("/pageable")
    public ResponseEntity<Map<String,Object>> pageable(@RequestParam(name = "page", defaultValue = "0") int page,@RequestParam(name = "size", defaultValue = "10") int size) { return ResponseEntity.ok(service.pageable(page,size)); }

    @GetMapping("/identifier/{productIdentifier}")
    public ResponseEntity<Product> getByIdentifier(@PathVariable("productIdentifier") String productIdentifier) { return service.findByIdentifier(productIdentifier).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable("categoryId") String categoryId) { return ResponseEntity.ok(service.findByCategory(categoryId)); }
}
