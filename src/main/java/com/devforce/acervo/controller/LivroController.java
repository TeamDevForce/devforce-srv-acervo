package com.devforce.acervo.controller;

import com.devforce.acervo.controller.dto.request.LivroRequestDTO;
import com.devforce.acervo.controller.dto.response.LivroResponseDTO;
import com.devforce.acervo.domain.Livro;
import com.devforce.acervo.mapper.LivroMapper;
import com.devforce.acervo.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController implements LivroOpenApi {

    private final LivroService service;
    private final LivroMapper mapper;

    @Override
    @PostMapping
    public ResponseEntity<LivroResponseDTO> cadastrar(
            @Valid @RequestBody LivroRequestDTO request) {

        Livro livro = mapper.toDomain(request);

        Livro cadastrado = service.cadastrar(livro);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapper.toResponse(cadastrado));
    }

}