package com.devforce.acervo.controller.dto.response;

import com.devforce.acervo.domain.enums.Categoria;

public record CategoriaResponseDTO(
        String codigo,
        String descricao
) {

    public static CategoriaResponseDTO from(Categoria categoria) {
        return new CategoriaResponseDTO(
                categoria.name(),
                categoria.getDescricao()
        );
    }
}