package com.devforce.acervo.mapper;

import com.devforce.acervo.controller.dto.request.AutorRequestDTO;
import com.devforce.acervo.controller.dto.request.LivroRequestDTO;
import com.devforce.acervo.controller.dto.response.LivroResponseDTO;
import com.devforce.acervo.domain.Autor;
import com.devforce.acervo.domain.Livro;
import com.devforce.acervo.entity.AutorEntity;
import com.devforce.acervo.entity.LivroEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LivroMapper {

    @Mapping(target = "id", ignore = true)
    Livro toDomain(LivroRequestDTO request);

    @Mapping(target = "autores", ignore = true)
    LivroEntity toEntity(Livro livro);

    Livro toDomain(LivroEntity entity);

    LivroResponseDTO toResponse(Livro livro);

    Autor toDomain(AutorRequestDTO request);

    Autor toDomain(AutorEntity entity);

}