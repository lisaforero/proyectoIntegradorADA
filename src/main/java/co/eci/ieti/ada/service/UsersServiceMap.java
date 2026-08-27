package co.eci.ieti.ada.service;

import co.eci.ieti.ada.model.User;
import org.springframework.stereotype.Service;
import java.util.*;

//@Service
public class UsersServiceMap implements UsersService {
    private final Map<String, User> users = new HashMap<>();

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(UUID.randomUUID().toString());
        }
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public Optional<User> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public User update(User user, String userId) {
        if (users.containsKey(userId)) {
            user.setId(userId);
            users.put(userId, user);
            return user;
        }
        return null;
    }

    @Override
    public void deleteById(String id) {
        users.remove(id);
    }
}