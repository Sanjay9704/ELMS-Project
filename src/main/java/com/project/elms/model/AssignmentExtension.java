package com.project.elms.model;

import jakarta.persistence.*;
//import java.util.Date;
import java.time.LocalDate;     // Added for clean calendar dates
import java.time.LocalDateTime;

/**
 * Tracks instructor-granted extensions for a specific student on a specific assignment.
 * When an extension exists, the student can still take/submit the assignment even if past due.
 */
@Entity
@Table(
    name = "assignment_extension",
    uniqueConstraints = @UniqueConstraint(columnNames = {"assignment_id", "student_id"})
)
public class AssignmentExtension {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "assignment_id", nullable = false)
    private Long assignmentId;

    @Column(name = "student_id", nullable = false)
    private Integer studentId;

    @Column(name = "granted_by_instructor_id", nullable = false)
    private Integer grantedByInstructorId;


    @Column(name = "granted_at", nullable = false)
    private LocalDateTime grantedAt = LocalDateTime.now();

    /** Optional extended deadline. If null, the extension is open-ended (instructor decides). */
   
    @Column(name = "new_due_date")
    private LocalDate newDueDate;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    public AssignmentExtension() {}

    public AssignmentExtension(Long assignmentId, Integer studentId, Integer grantedByInstructorId, LocalDate newDueDate, String note) {
        this.assignmentId = assignmentId;
        this.studentId = studentId;
        this.grantedByInstructorId = grantedByInstructorId;
        this.grantedAt = LocalDateTime.now();
        this.newDueDate = newDueDate;
        this.note = note;
    }

    public Long getId() { return id; }
    public Long getAssignmentId() { return assignmentId; }
    public void setAssignmentId(Long assignmentId) { this.assignmentId = assignmentId; }
    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }
    public Integer getGrantedByInstructorId() { return grantedByInstructorId; }
    public void setGrantedByInstructorId(Integer grantedByInstructorId) { this.grantedByInstructorId = grantedByInstructorId; }
    public LocalDateTime getGrantedAt() { return grantedAt; }
    public void setGrantedAt(LocalDateTime grantedAt) { this.grantedAt = grantedAt; }

    // Updated to LocalDate
    public LocalDate getNewDueDate() { return newDueDate; }
    public void setNewDueDate(LocalDate newDueDate) { this.newDueDate = newDueDate; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
