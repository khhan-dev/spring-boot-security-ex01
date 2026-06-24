package com.example.jwt.user;

import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryUserRepository {

    private final ConcurrentMap<String, AppUser> users = new ConcurrentHashMap<>();

    public AppUser save(AppUser user) {
        AppUser existing = users.putIfAbsent(user.username(), user);
        if (existing != null) {
            throw new UserAlreadyExistsException(user.username());
        }
        return user;
    }

    public Optional<AppUser> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}
