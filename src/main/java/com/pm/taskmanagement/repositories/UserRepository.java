package com.pm.taskmanagement.repositories;

import com.pm.taskmanagement.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    public final List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1, "admin", "admin@gmail.com", "ADMIN"));
        users.add(new User(2, "dai", "dai@gmail.com", "USER"));
        users.add(new User(3, "ha", "ha@gmail.com", "MANAGER"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    public User save(User user) {
        users.add(user);
        return user;
    }

    public User save(int id, User newUser) {
        User oldUser = findById(id);
        if (oldUser == null) {
            return null;
        }
        oldUser.setUsername(newUser.getUsername());
        oldUser.setEmail(newUser.getEmail());
        oldUser.setRole(newUser.getRole());
        return oldUser;
    }

    public User deleteById(int id) {
        User user = findById(id);
        if (user == null) {
            return null;
        }
        users.remove(user);
        return user;
    }
}