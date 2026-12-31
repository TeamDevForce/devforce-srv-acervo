package com.devforce.acervo.controller.dto.request;

import jakarta.validation.constraints.Size;
import java.util.UUID;

public record AutorRequestDTO(

        UUID id,

        @Size(max = 200)
        String nome
){}
