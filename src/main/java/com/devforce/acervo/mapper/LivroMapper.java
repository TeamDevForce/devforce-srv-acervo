package com.devforce.acervo.mapper;

import com.devforce.acervo.controller.dto.request.LivroRequestDTO;
import com.devforce.acervo.controller.dto.response.LivroResponseDTO;
import com.devforce.acervo.domain.Livro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.devforce.acervo.entity.LivroEntity;

@Mapper(componentModel = "spring")
public interface LivroMapper {

    @Mapping(target = "id", ignore = true)
    Livro toDomain(LivroRequestDTO request);

    LivroEntity toEntity(Livro livro);

    Livro toDomain(LivroEntity entity);

    LivroResponseDTO toResponse(Livro livro);

}

