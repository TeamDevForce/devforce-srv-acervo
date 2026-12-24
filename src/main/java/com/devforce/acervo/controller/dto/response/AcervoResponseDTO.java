package com.devforce.acervo.controller.dto.response;

import java.util.UUID;

public record AcervoResponseDTO(
        UUID id,
        String nomeLivro,
        String editora,
        String isbn,
        Integer anoPublicacao
) {}
