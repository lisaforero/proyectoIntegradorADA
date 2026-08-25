package co.eci.ieti.ada.service;

import co.eci.ieti.ada.model.User;

import java.util.List;
import java.util.Optional;

public interface UsersService {
    User save(User user);                // Create
    Optional<User> findById(String id);  // Read
    List<User> findAll();                // Read all
    User update(User user, String userId); // Update
    void deleteById(String id);          // Delete
}