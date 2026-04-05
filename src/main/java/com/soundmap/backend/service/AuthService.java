package com.soundmap.backend.service;

import com.soundmap.backend.dto.LoginRequest;
import com.soundmap.backend.dto.LoginResponse;
import com.soundmap.backend.dto.RegisterRequest;
import com.soundmap.backend.dto.UserResponse;
import com.soundmap.backend.entity.User;
import com.soundmap.backend.exception.InvalidCredentialsException;
import com.soundmap.backend.exception.UserAlreadyExistsException;
import com.soundmap.backend.exception.UserNotFoundException;
import com.soundmap.backend.mapper.UserMapper;
import com.soundmap.backend.repository.UserRepository;
import com.soundmap.backend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    public UserResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("El email ya está registrado");
        }
        User user = buildUser(request);
        userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    public LoginResponse login(LoginRequest request) {
        User user = findUserByEmail(request.getEmail());
        validatePassword(request.getPassword(), user.getPassword());
        return buildLoginResponse(user.getEmail());
    }

    public UserResponse getCurrentUser(String email) {
        return userMapper.toUserResponse(findUserByEmail(email));
    }

    private User buildUser(RegisterRequest request) {
        return User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(encoder.encode(request.getPassword()))
                .bio("")
                .avatarUrl("")
                .build();
    }

    private User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));
    }

    private void validatePassword(String rawPassword, String encodedPassword) {
        if (!encoder.matches(rawPassword, encodedPassword)) {
            throw new InvalidCredentialsException("Contraseña incorrecta");
        }
    }

    private LoginResponse buildLoginResponse(String email) {
        LoginResponse response = new LoginResponse();
        response.setToken(jwtUtil.generateToken(email));
        return response;
    }
}
