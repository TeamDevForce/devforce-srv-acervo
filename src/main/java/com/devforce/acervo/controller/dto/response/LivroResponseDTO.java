package com.devforce.acervo.controller.dto.response;

import com.devforce.acervo.domain.enums.Categoria;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record LivroResponseDTO(
        UUID id,
        String titulo,
        List<AutorResponseDTO> autores,
        Set<Categoria> categorias,
        String editora,
        Integer anoPublicacao,
        String isbn

) {}
