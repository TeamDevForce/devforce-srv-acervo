package com.devforce.acervo.repository;

import com.devforce.acervo.entity.LivroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LivroRepository extends JpaRepository<LivroEntity, Long> {

    boolean existsByIsbn(String isbn);

    Optional<LivroEntity> findByIsbn(String isbn);
}
