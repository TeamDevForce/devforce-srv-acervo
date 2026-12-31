package com.devforce.acervo.service;
import com.devforce.acervo.domain.Autor;
import com.devforce.acervo.domain.Livro;
import com.devforce.acervo.entity.AutorEntity;
import com.devforce.acervo.entity.LivroEntity;
import com.devforce.acervo.exception.BusinessException;
import com.devforce.acervo.mapper.LivroMapper;
import com.devforce.acervo.repository.AutorRepository;
import com.devforce.acervo.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class   LivroService {

    private final LivroRepository repository;
    private final AutorRepository autorRepository;
    private final LivroMapper mapper;

    @Transactional
    public Livro cadastrar(Livro livro) {
        validarIsbn(livro.getIsbn());

        List<AutorEntity> autores = resolverAutores(livro.getAutores());

        LivroEntity entity = mapper.toEntity(livro);
        entity.setAutores(autores);

        return mapper.toDomain(repository.save(entity));
    }

    private List<AutorEntity> resolverAutores(List<Autor> autores) {
        Set<UUID> ids = validarAutores(autores);
        Map<UUID, AutorEntity> existentes = buscarAutoresExistentes(ids);

        List<AutorEntity> resultado = new ArrayList<>(autores.size());
        List<AutorEntity> novos = new ArrayList<>();

        for (Autor autor : autores) {
            if (autor.getId() != null) {
                resultado.add(existentes.get(autor.getId()));
                continue;
            }

            AutorEntity novo = criarAutor(autor.getNome());

            novos.add(novo);
            resultado.add(novo);
        }

        if (!novos.isEmpty()) {
            autorRepository.saveAll(novos);
        }

        return resultado;
    }

    private Set<UUID> validarAutores(List<Autor> autores) {
        if (autores == null || autores.isEmpty()) {
            throw new BusinessException("Informe pelo menos um autor");
        }

        Set<UUID> ids = new HashSet<>();

        for (Autor autor : autores) {
            if (autor == null) {
                throw new BusinessException("Autor inválido");
            }

            if (autor.getId() != null) {
                validarAutorExistente(autor, ids);
                continue;
            }

            validarNovoAutor(autor);
        }
        return ids;
    }

    private void validarAutorExistente(Autor autor, Set<UUID> ids) {
        if (autor.getNome() != null) {
            throw new BusinessException(
                    "Informe somente o ID do autor existente"
            );
        }

        if (!ids.add(autor.getId())) {
            throw new BusinessException("Autor repetido");
        }
    }

    private void validarNovoAutor(Autor autor) {
        if (autor.getNome() == null || autor.getNome().isBlank()) {
            throw new BusinessException("Informe o nome do novo autor");
        }
    }

    private Map<UUID, AutorEntity> buscarAutoresExistentes(Set<UUID> ids) {
        if (ids.isEmpty()) {
            return Map.of();
        }

        Map<UUID, AutorEntity> autores = autorRepository.findAllById(ids)
                .stream()
                .collect(Collectors.toMap(
                        AutorEntity::getId,
                        Function.identity()
                ));

        if (autores.size() != ids.size()) {
            throw new BusinessException("Autor não encontrado");
        }

        return autores;
    }

    private AutorEntity criarAutor(String nome) {
        AutorEntity autor = new AutorEntity();
        autor.setNome(nome.strip());

        return autor;
    }

    private void validarIsbn(String isbn) {
        if (isbn != null && repository.existsByIsbn(isbn)) {
            throw new BusinessException(
                    "Já existe um livro cadastrado com este ISBN"
            );
        }
    }
}