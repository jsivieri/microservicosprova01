package br.ifmt.userapi.repositories;

import br.ifmt.userapi.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User u);
    Optional<User> findById(String id);
    Optional<User> findByCpf(String cpf);
    List<User> findAll();
    void deleteById(String id);
}
