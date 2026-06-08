package com.project.elms.repository;

import com.project.elms.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    // Supports clean entity query derivations matching both Integer & Long criteria parameters
    List<Assignment> findByCourse_CourseId(Long courseId);
    
    // Kept to maintain compatibility with your original service-layer calls
    List<Assignment> findByCourse_CourseId(Integer courseId);

    /**
     * Fetch assignments for all courses a student is enrolled in via course_enrollment table.
     */
    @Query(value = "SELECT a.* FROM assignment a " +
                   "JOIN course_enrollment ce ON a.course_id = ce.course_id " +
                   "WHERE ce.student_id = :studentId", 
           nativeQuery = true)
    List<Assignment> findAssignmentsByStudentId(@Param("studentId") Integer studentId);
}