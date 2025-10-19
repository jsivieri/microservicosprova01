package br.ifmt.productapi.controller;

import br.ifmt.productapi.model.Category;
import br.ifmt.productapi.model.dto.CategoryDTO;
import br.ifmt.productapi.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/category")
public class CategoryController {
    private final CategoryService service = new CategoryService();

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody CategoryDTO c) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(c));
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAll() { return ResponseEntity.ok(service.findAll()); }

    @GetMapping("/pageable")
    public ResponseEntity<Map<String,Object>> pageable(@RequestParam(name = "page", defaultValue = "0") int page,
                                                       @RequestParam(name = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(service.pageable(page,size));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> update(@PathVariable("id") String id, @RequestBody CategoryDTO c) {
        return ResponseEntity.ok(service.update(id,c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) { 
        try { service.delete(id); return ResponseEntity.noContent().build(); }
        catch (RuntimeException ex) { return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); }
    }
}
