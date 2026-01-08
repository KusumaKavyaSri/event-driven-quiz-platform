package com.quiz.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.quiz.auth.dto.LoginRequest;
import com.quiz.auth.dto.LoginResponse;
import com.quiz.auth.dto.RegisterRequest;
import com.quiz.auth.dto.RegisterResponse;
import com.quiz.auth.dto.Role;
import com.quiz.auth.entity.UserEntity;
import com.quiz.auth.exception.InvalidCredentialsException;
import com.quiz.auth.exception.UserAlreadyExistsException;
import com.quiz.auth.repository.UserRepository;

@Service
public class AuthServiceImpl implements AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public RegisterResponse register(RegisterRequest request) {

		userRepository.findByUsername(request.username()).ifPresent(user -> {
			throw new UserAlreadyExistsException("Username already exists");
		});

		UserEntity user = new UserEntity(request.username(), passwordEncoder.encode(request.password()), Role.USER);

		UserEntity saved = userRepository.save(user);

		return new RegisterResponse(saved.getId(), saved.getUsername(), saved.getRole());
	}

	@Override
	public LoginResponse login(LoginRequest request) {

		UserEntity user = userRepository.findByUsername(request.username())
				.orElseThrow(() -> new RuntimeException("Invalid username or password"));

		if (!passwordEncoder.matches(request.password(), user.getPassword())) {
			throw new InvalidCredentialsException("Invalid username or password");
		}

		return new LoginResponse("Login successful");
	}
}
