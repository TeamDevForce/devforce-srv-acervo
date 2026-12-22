package com.devforce.acervo.controller.dto.response;

import java.util.UUID;

public record ProdutoResponseDTO(
        UUID id,
        String nomeLivro,
        String editora,
        String isbn,
        Integer anoPublicacao
) {}
