package com.devforce.acervo.domain;

import com.devforce.acervo.domain.enums.Categoria;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livro {

    private UUID id;
    private String titulo;
    private String editora;
    private Integer anoPublicacao;
    private String isbn;
    private Set<Categoria> categorias;
    private List<Autor> autores = new ArrayList<>();

}