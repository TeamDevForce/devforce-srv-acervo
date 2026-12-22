package com.devforce.acervo.service;

import com.devforce.acervo.domain.Livro;
import com.devforce.acervo.entity.LivroEntity;
import com.devforce.acervo.exception.BusinessException;
import com.devforce.acervo.mapper.LivroMapper;
import com.devforce.acervo.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository repository;
    private final LivroMapper mapper;

    public Livro cadastrar(Livro livro) {

        validarIsbn(livro.getIsbn());

        LivroEntity entity = mapper.toEntity(livro);

        LivroEntity salvo = repository.save(entity);

        return mapper.toDomain(salvo);
    }

    private void validarIsbn(String isbn) {

        if (isbn != null && repository.existsByIsbn(isbn)) {
            throw new BusinessException(
                    "Já existe um livro cadastrado com este ISBN"
            );
        }
    }
}