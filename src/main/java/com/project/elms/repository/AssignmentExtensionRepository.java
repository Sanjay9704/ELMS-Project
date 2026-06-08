package com.project.elms.repository;

import com.project.elms.model.AssignmentExtension;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssignmentExtensionRepository extends JpaRepository<AssignmentExtension, Long> {

    Optional<AssignmentExtension> findByAssignmentIdAndStudentId(Long assignmentId, Integer studentId);

    boolean existsByAssignmentIdAndStudentId(Long assignmentId, Integer studentId);

    List<AssignmentExtension> findByStudentId(Integer studentId);

    List<AssignmentExtension> findByAssignmentId(Long assignmentId);
    
}
