package com.crypto.lab5.dto;

public record LoginResponse(boolean success, String message, int remainingSteps) {
}
