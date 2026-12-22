package com.devforce.acervo.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Livro {

    private UUID id;
    private String titulo;
    private String autor;
    private String categoria;
    private String editora;
    private Integer anoPublicacao;
    private String isbn;

}