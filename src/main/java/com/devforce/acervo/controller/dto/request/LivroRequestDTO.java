package com.devforce.acervo.controller.dto.request;

import com.devforce.acervo.domain.enums.Categoria;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.ISBN;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record LivroRequestDTO(

        @NotBlank(message = "Título obrigatório")
        @Size(max = 200)
        String titulo,

        @NotBlank(message = "Editora obrigatória")
        @Size(max = 200)
        String editora,

        @Positive
        Integer anoPublicacao,

        @ISBN(type = ISBN.Type.ANY)
        String isbn,

        @NotEmpty(message = "Informe pelo menos um autor")
        List<@NotNull @Valid AutorRequestDTO> autores,

        @NotEmpty(message = "Informe pelo menos uma categoria")
        Set<@NotNull(message = "Categoria inválida") Categoria> categorias

) {}