package com.devforce.acervo.controller.dto.response;

import java.util.UUID;

public record LivroResponseDTO(
        UUID id,
        String titulo,
        String autor,
        String categoria,
        String editora,
        Integer anoPublicacao,
        String isbn

) {}
