package com.example.schoolmanager.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.schoolmanager.model.ScoreAudit;

@Repository
public interface ScoreAuditRepository extends JpaRepository<ScoreAudit, String> {
    
    // Lấy lịch sử chỉnh sửa của một con điểm
    List<ScoreAudit> findByScoreIdOrderByModifiedAtDesc(UUID scoreId);
}
