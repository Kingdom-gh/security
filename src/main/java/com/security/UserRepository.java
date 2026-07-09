package com.security;

import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {
    private static final String FILE_PATH = "user.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<User> findAll() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        return objectMapper.readValue(file, new TypeReference<List<User>>() {});
    }

    public Optional<User> findByUsername(String username) {
        return findAll().stream().filter(user -> user.getUsername().equals(username)).findFirst();
    }

    public void save(User user) {
        List<User> users = findAll();
        users.add(user);
        objectMapper.writeValue(new File(FILE_PATH), users);
    }
}
