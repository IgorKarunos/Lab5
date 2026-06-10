package com.crypto.lab5.service;

import com.crypto.lab5.dto.LoginRequest;
import com.crypto.lab5.dto.LoginResponse;
import com.crypto.lab5.dto.RegisterRequest;
import com.crypto.lab5.dto.UserStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class HashChainServiceImpl implements HashChainService {

    private final HashFunctionService hashFunctionService;

    // Хранилище пользователей: username -> (currentHash, remainingSteps)
    private final Map<String, UserState> users = new HashMap<>();

    @Override
    public UserStatus register(RegisterRequest request) {
        if (users.containsKey(request.username())) {
            throw new IllegalArgumentException("Пользователь уже существует");
        }

        if (request.chainLength() <= 0) {
            throw new IllegalArgumentException("Длина цепочки должна быть больше 0");
        }

        // Вычисляем H^N(password)
        String initialHash = hashFunctionService.hashMultipleTimes(
                request.password(),
                request.chainLength()
        );

        UserState state = new UserState(initialHash, request.chainLength());
        users.put(request.username(), state);

        return new UserStatus(request.username(), initialHash, request.chainLength());
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        UserState state = users.get(request.username());

        if (state == null) {
            return new LoginResponse(false, "Пользователь не найден", 0);
        }

        if (state.remainingSteps == 0) {
            return new LoginResponse(false, "Цепочка хешей исчерпана. Требуется перерегистрация.", 0);
        }

        // Проверяем: H(полученное) == текущий хеш?
        String computedHash = hashFunctionService.hash(request.hashValue());

        if (computedHash.equals(state.currentHash)) {
            // Успешный логин: обновляем состояние
            state.currentHash = request.hashValue();
            state.remainingSteps--;

            return new LoginResponse(
                    true,
                    "Авторизация успешна",
                    state.remainingSteps
            );
        } else {
            return new LoginResponse(
                    false,
                    "Неверный одноразовый пароль",
                    state.remainingSteps
            );
        }
    }

    @Override
    public UserStatus getStatus(String username) {
        UserState state = users.get(username);
        if (state == null) {
            throw new IllegalArgumentException("Пользователь не найден");
        }
        return new UserStatus(username, state.currentHash, state.remainingSteps);
    }

    // Внутренний класс для хранения состояния пользователя
    private static class UserState {
        String currentHash;
        int remainingSteps;

        UserState(String currentHash, int remainingSteps) {
            this.currentHash = currentHash;
            this.remainingSteps = remainingSteps;
        }
    }
}
