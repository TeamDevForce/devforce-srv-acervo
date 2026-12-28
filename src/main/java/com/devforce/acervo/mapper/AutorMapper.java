package com.devforce.acervo.mapper;

import com.devforce.acervo.controller.dto.request.AutorRequestDTO;
import com.devforce.acervo.controller.dto.request.LivroRequestDTO;
import com.devforce.acervo.controller.dto.response.LivroResponseDTO;
import com.devforce.acervo.domain.Autor;
import com.devforce.acervo.domain.Livro;
import com.devforce.acervo.entity.AutorEntity;
import com.devforce.acervo.entity.LivroEntity;
import org.mapstruct.Mapping;

public interface AutorMapper {

    @Mapping(target = "nome", ignore = true)
    Autor toDomain(AutorRequestDTO request);

    AutorEntity toEntity(Livro livro);

    Livro toDomain(LivroEntity entity);

    LivroResponseDTO toResponse(Livro livro);
}
