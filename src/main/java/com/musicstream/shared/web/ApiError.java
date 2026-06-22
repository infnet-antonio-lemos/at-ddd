package com.musicstream.shared.web;

import java.util.List;

/**
 * Corpo padronizado de erro da API.
 */
public record ApiError(int status, String error, List<String> messages) {

    public static ApiError of(int status, String error, String message) {
        return new ApiError(status, error, List.of(message));
    }

    public static ApiError of(int status, String error, List<String> messages) {
        return new ApiError(status, error, messages);
    }
}
