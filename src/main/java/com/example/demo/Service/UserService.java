package com.example.demo.Service;

import com.example.demo.DTOs.UserDTO;
import com.example.demo.Model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {
    private final Map<Integer, User> storage =  new LinkedHashMap<>();
    private Integer id = 1;

    public UserService() {

    }

    public List<User> getUsers() {
        return new ArrayList<>(storage.values());
    }

    public Optional<User> getUser(Integer id) {
        return Optional.ofNullable(storage.get(id));
    }

    public User save(UserDTO userDTO) {
        Integer id = this.id;
        this.id++;
        User user = new User(id,  userDTO.getName(), userDTO.getEmail());
        storage.put(id, user);
        return user;
    }

    public Optional<User> update(Integer id, UserDTO userDTO) {
        User existing = storage.get(id);
        if (existing != null) {
            existing.setName(userDTO.getName());
            existing.setEmail(userDTO.getEmail());
            return Optional.of(existing);
        }
        return Optional.empty();
    }

    public Optional<User> delete(Integer id) {
        User user = storage.get(id);
        if (user != null) {
            storage.remove(id);
            return Optional.of(user);
        }
        return Optional.empty();
    }
}
