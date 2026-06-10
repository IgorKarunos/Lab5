package com.crypto.lab5.service;

import com.crypto.lab5.dto.LoginRequest;
import com.crypto.lab5.dto.LoginResponse;
import com.crypto.lab5.dto.RegisterRequest;
import com.crypto.lab5.dto.UserStatus;

public interface HashChainService {
    UserStatus register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    UserStatus getStatus(String username);
}
