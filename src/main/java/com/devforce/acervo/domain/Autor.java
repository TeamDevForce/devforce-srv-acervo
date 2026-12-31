package com.devforce.acervo.domain;

import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Autor {

    private UUID id;
    private String nome;

}