package com.example.jwt.auth;

import com.example.jwt.security.JwtTokenProvider;
import com.example.jwt.user.AppUser;
import com.example.jwt.user.InMemoryUserRepository;
import com.example.jwt.user.UserAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final InMemoryUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthService(InMemoryUserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public AuthResponse signup(AuthRequest request) {
        try {
            AppUser user = userRepository.save(new AppUser(
                    request.username(),
                    passwordEncoder.encode(request.password())
            ));
            return issueToken(user.username());
        } catch (UserAlreadyExistsException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, ex.getMessage(), ex);
        }
    }

    public AuthResponse login(AuthRequest request) {
        AppUser user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.password(), user.passwordHash())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        return issueToken(user.username());
    }

    private AuthResponse issueToken(String username) {
        return new AuthResponse(username, jwtTokenProvider.createToken(username));
    }
}
