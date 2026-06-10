package com.crypto.lab5.service;

public interface HashFunctionService {
    String hash(String input);

    String hashMultipleTimes(String input, int times);
}