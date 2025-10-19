package br.ifmt.userapi.services;

import br.ifmt.userapi.model.User;
import br.ifmt.userapi.model.dto.UserDTO;
import br.ifmt.userapi.repositories.InMemoryUserRepository;
import br.ifmt.userapi.repositories.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

public class UserService {
    private final UserRepository repo;
    private final Set<String> deletedIds = new HashSet<>();

    public UserService() { this.repo = new InMemoryUserRepository(); }

    public User create(UserDTO dto) {
        User u = new User();
        u.setId(UUID.randomUUID().toString());
        u.setNome(dto.getNome());
        u.setCpf(dto.getCpf());
        u.setEndereco(dto.getEndereco());
        u.setEmail(dto.getEmail());
        u.setTelefone(dto.getTelefone());
        u.setDataCadastro(new Date().toString());
        return repo.save(u);
    }

    public Optional<User> findById(String id) { return repo.findById(id); }
    public Optional<User> findByCpf(String cpf) { return repo.findByCpf(cpf); }
    public List<User> findAll() { return repo.findAll(); }
    public List<User> searchByName(String nome) {
        return findAll().stream().filter(u -> u.getNome()!=null && u.getNome().contains(nome==null?"":nome)).collect(Collectors.toList());
    }
    public Map<String,Object> pageable(int page, int size) {
        List<User> list = findAll();
        int from = Math.min(page*size, list.size());
        int to = Math.min(from+size, list.size());
        Map<String,Object> resp = new HashMap<>();
        resp.put("content", list.subList(from,to));
        resp.put("totalElements", list.size());
        return resp;
    }

    public Optional<User> patch(String id, Map<String,Object> updates) {
    Optional<User> opt = repo.findById(id);
    if (!opt.isPresent()) return Optional.empty();
        User existing = opt.get();
        if (updates.containsKey("endereco")) existing.setEndereco((String) updates.get("endereco"));
        if (updates.containsKey("telefone")) existing.setTelefone((String) updates.get("telefone"));
        repo.save(existing);
        return Optional.of(existing);
    }

    public boolean deleteById(String id) {
            if (deletedIds.contains(id)) return false;
        Optional<User> opt = repo.findById(id);
        if (opt.isPresent()) {
            repo.deleteById(id);
            deletedIds.add(id);
            return true;
        }
    return false;
    }
}
