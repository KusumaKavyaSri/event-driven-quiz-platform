package com.quiz.auth.service;

import org.springframework.stereotype.Service;

import com.quiz.auth.dto.RegisterRequest;
import com.quiz.auth.dto.RegisterResponse;
import com.quiz.auth.dto.Role;
import com.quiz.auth.entity.UserEntity;
import com.quiz.auth.exception.UserAlreadyExistsException;
import com.quiz.auth.repository.UserRepository;

@Service
public class AuthServiceImpl implements AuthService {

	private final UserRepository userRepository;

	public AuthServiceImpl(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	@Override
	public RegisterResponse register(RegisterRequest request) {

		userRepository.findByUsername(request.username()).ifPresent(user -> {
			throw new UserAlreadyExistsException("Username already exists");
		});

		UserEntity user = new UserEntity(request.username(), request.password(), Role.USER);

		UserEntity saved = userRepository.save(user);

		return new RegisterResponse(saved.getId(), saved.getUsername(), saved.getRole());
	}
}
