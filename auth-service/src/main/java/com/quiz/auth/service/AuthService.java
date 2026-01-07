package com.quiz.auth.service;

import com.quiz.auth.dto.RegisterRequest;
import com.quiz.auth.dto.RegisterResponse;

public interface AuthService {

	RegisterResponse register(RegisterRequest request);
}
