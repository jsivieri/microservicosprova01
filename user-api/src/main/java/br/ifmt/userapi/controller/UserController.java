package br.ifmt.userapi.controller;

import br.ifmt.userapi.model.User;
import br.ifmt.userapi.model.dto.UserDTO;
import br.ifmt.userapi.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService service = new UserService();
    private final Set<String> deletedIds = new HashSet<>();

    @PostMapping
    public ResponseEntity<User> create(@RequestBody UserDTO user) {
        User created = service.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable("id") String id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{cpf}/cpf")
    public ResponseEntity<User> getByCpf(@PathVariable("cpf") String cpf) {
        return service.findByCpf(cpf).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<User>> searchByName(@RequestParam(name = "nome", required = false) String nome) {
        return ResponseEntity.ok(service.searchByName(nome));
    }

    @GetMapping("/pageable")
    public ResponseEntity<Map<String, Object>> pageable(@RequestParam(name = "page", defaultValue = "0") int page,
                                                         @RequestParam(name = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(service.pageable(page,size));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<User> patch(@PathVariable("id") String id, @RequestBody Map<String, Object> updates) {
        return service.patch(id, updates).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) {
        if (deletedIds.contains(id)) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        if (service.findById(id).isPresent()) {
            service.deleteById(id);
            deletedIds.add(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}
