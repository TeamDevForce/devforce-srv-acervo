package com.devforce.acervo.controller;

import com.devforce.acervo.controller.dto.response.CategoriaResponseDTO;
import com.devforce.acervo.domain.enums.Categoria;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private static final List<CategoriaResponseDTO> CATEGORIAS =
            Arrays.stream(Categoria.values())
                    .map(CategoriaResponseDTO::from)
                    .toList();

    @GetMapping
    public List<CategoriaResponseDTO> listar() {
        return CATEGORIAS;
    }
}