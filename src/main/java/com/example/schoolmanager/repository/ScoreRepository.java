package com.example.schoolmanager.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.schoolmanager.model.Score;

@Repository
public interface ScoreRepository extends JpaRepository<Score, String> {
    
    // Lấy điểm cho một sinh viên trong một khoá học
    @Query("SELECT s FROM Score s WHERE s.student.id = :studentId AND s.course.id = :courseId AND s.deletedAt IS NULL")
    List<Score> findByStudentAndCourse(@Param("studentId") UUID studentId, @Param("courseId") UUID courseId);
    
    // Lấy toàn bộ điểm thành phần của một lớp học phần
    @Query("SELECT s FROM Score s WHERE s.course.id = :courseId AND s.deletedAt IS NULL")
    List<Score> findByCourseId(@Param("courseId") UUID courseId);
    
    // Lấy điểm cho một loại điểm
    @Query("SELECT s FROM Score s WHERE s.scoreType.id = :scoreTypeId AND s.deletedAt IS NULL")
    List<Score> findByScoreTypeId(@Param("scoreTypeId") UUID scoreTypeId);
    
    // Lấy điểm cho một sinh viên
    @Query("SELECT s FROM Score s WHERE s.student.id = :studentId AND s.deletedAt IS NULL")
    List<Score> findByStudentId(@Param("studentId") UUID studentId);
    
    // Kiểm tra nếu đã có điểm
    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Score s " +
           "WHERE s.student.id = :studentId AND s.course.id = :courseId AND s.scoreType.id = :scoreTypeId AND s.deletedAt IS NULL")
    boolean existsByStudentAndCourseAndScoreType(@Param("studentId") UUID studentId, 
                                                  @Param("courseId") UUID courseId,
                                                  @Param("scoreTypeId") UUID scoreTypeId);
    
    // Tìm điểm để update
    @Query("SELECT s FROM Score s WHERE s.student.id = :studentId AND s.course.id = :courseId AND s.scoreType.id = :scoreTypeId AND s.deletedAt IS NULL")
    Optional<Score> findForUpsert(@Param("studentId") UUID studentId,
                                  @Param("courseId") UUID courseId,
                                  @Param("scoreTypeId") UUID scoreTypeId);
}
