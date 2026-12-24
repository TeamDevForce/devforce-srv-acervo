package com.devforce.acervo.controller.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.ISBN;

public record LivroRequestDTO(
        @NotBlank(message = "Título obrigatório")
        @Size(max = 200)
        String titulo,

        @NotBlank(message = "Editora obrigatória")
        @Size(max = 200)
        String editora,

        @NotBlank(message = "Autor é obrigatório")
        @Size(max = 200)
        String autor,

        @NotBlank(message = "Categoria obrigatória")
        @Size(max = 200)
        String categoria,

        @Positive(message = "Ano inválido")
        Integer anoPublicacao,

        @ISBN(type = ISBN.Type.ANY,
                message = "ISBN inválido")
        String isbn
) {}
