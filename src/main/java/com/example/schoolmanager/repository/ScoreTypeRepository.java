package com.example.schoolmanager.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.schoolmanager.model.ScoreType;

@Repository
public interface ScoreTypeRepository extends JpaRepository<ScoreType, UUID> {
    Optional<ScoreType> findByTypeName(String typeName);
}
