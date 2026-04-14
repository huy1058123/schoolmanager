package com.example.schoolmanager.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.schoolmanager.model.Score;

@Repository
public interface ScoreRepository extends JpaRepository<Score, String> {

    // Lấy điểm cho một sinh viên trong một khoá học
    List<Score> findByStudentIdAndCourseIdAndDeletedAtIsNull(String studentId, String courseId);

    // Lấy toàn bộ điểm của một khoá học
    List<Score> findByCourseIdAndDeletedAtIsNull(String courseId);

    // Lấy điểm theo loại điểm
    List<Score> findByScoreTypeIdAndDeletedAtIsNull(String scoreTypeId);

    // Lấy điểm của một sinh viên
    List<Score> findByStudentIdAndDeletedAtIsNull(String studentId);

    // Kiểm tra nếu đã có điểm
    boolean existsByStudentIdAndCourseIdAndScoreTypeIdAndDeletedAtIsNull(
            String studentId,
            String courseId,
            String scoreTypeId
    );

    // Tìm để update (upsert)
    Optional<Score> findByStudentIdAndCourseIdAndScoreTypeIdAndDeletedAtIsNull(
            String studentId,
            String courseId,
            String scoreTypeId
    );
}