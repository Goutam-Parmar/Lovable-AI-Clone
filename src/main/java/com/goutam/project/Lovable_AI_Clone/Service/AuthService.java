package com.goutam.project.Lovable_AI_Clone.Service;

import com.goutam.project.Lovable_AI_Clone.dto.auth.AuthResponse;
import com.goutam.project.Lovable_AI_Clone.dto.auth.LoginRequest;
import com.goutam.project.Lovable_AI_Clone.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);


    AuthResponse login(LoginRequest request);
}
