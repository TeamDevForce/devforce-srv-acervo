package com.devforce.acervo.repository;

import com.devforce.acervo.entity.AutorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AutorRepository extends JpaRepository<AutorEntity, UUID> {
}
