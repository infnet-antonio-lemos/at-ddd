package com.musicstream.shared.domain;

/**
 * Lancada quando um recurso referenciado por identidade nao existe.
 * Mapeada para HTTP 404 na borda da aplicacao.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
