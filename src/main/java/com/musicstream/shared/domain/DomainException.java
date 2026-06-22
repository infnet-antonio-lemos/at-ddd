package com.musicstream.shared.domain;

/**
 * Excecao base para violacoes de invariantes do dominio.
 * Sinaliza que uma regra de negocio impediu a operacao (mapeada para HTTP 422/409 na borda).
 */
public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }
}
