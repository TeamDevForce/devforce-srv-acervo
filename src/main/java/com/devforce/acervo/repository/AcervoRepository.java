package com.devforce.acervo.repository;

import com.devforce.acervo.entity.AcervoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AcervoRepository extends JpaRepository<AcervoEntity, UUID> {
}
