package com.devforce.acervo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table( name = "acervo")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AcervoEntity {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID id;
}
