package com.quiz.auth.service;

import com.quiz.auth.dto.LoginRequest;
import com.quiz.auth.dto.LoginResponse;
import com.quiz.auth.dto.RegisterRequest;
import com.quiz.auth.dto.RegisterResponse;

public interface AuthService {

	RegisterResponse register(RegisterRequest request);

	LoginResponse login(LoginRequest request);
}
