package com.devforce.acervo.entity;

import com.devforce.acervo.domain.enums.Categoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "livro")
public class LivroEntity {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 200)
    private String editora;

    @Column(name = "ano_publicacao")
    private Integer anoPublicacao;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "livro_categoria",
            joinColumns = @JoinColumn(name = "livro_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "categoria", nullable = false, length = 50)
    private Set<Categoria> categorias = new HashSet<>();

    @Column(length = 13, unique = true)
    private String isbn;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "autor_livro",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<AutorEntity> autores = new ArrayList<>();

}
