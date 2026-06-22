package com.musicstream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicacao de streaming de musica com autorizador antifraude.
 */
@SpringBootApplication
public class MusicStreamApplication {

    public static void main(String[] args) {
        SpringApplication.run(MusicStreamApplication.class, args);
    }
}
