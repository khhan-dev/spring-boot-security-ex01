package com.example.jwt.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final InMemoryUserRepository userRepository;

    public UserController(InMemoryUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public UsersResponse users() {
        return new UsersResponse(userRepository.findAll().stream()
                .map(user -> new UserSummary(user.username()))
                .toList());
    }
}
