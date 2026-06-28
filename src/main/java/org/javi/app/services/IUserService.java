package org.javi.app.services;

import org.javi.app.entities.User;

import java.util.List;

public interface IUserService {
    List<User> findAll();
    User save(User user);
    boolean existsByUsername(String username);
}
