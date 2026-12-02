package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.model.User;
import com.impal3d.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User create(User user) {
        return repository.save(user);
    }
}
