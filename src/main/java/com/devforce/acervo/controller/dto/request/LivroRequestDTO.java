package com.devforce.acervo.controller.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.ISBN;

public record ProdutoRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres")
        String nomeLivro,

        @NotBlank(message = "A editora é obrigatória")
        @Size(max = 100, message = "A editora deve ter no máximo 100 caracteres")
        String editora,

        @NotBlank(message = "O ISBN é obrigatório")
        @ISBN(message = "ISBN inválido. Informe um ISBN-10 ou ISBN-13 válido")
        String isbn,

        @Min(value = 1000, message = "Ano inválido") Integer anoPublicacao
) {}
