package com.acme.hello.platform.learning.domain.exceptions;

import com.acme.hello.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

/**
 * Exception thrown when a student cannot be found by {@link AcmeStudentRecordId}.
 */
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(AcmeStudentRecordId studentRecordId) {
        super("Student with Acme student record id %s not found".formatted(studentRecordId.studentRecordId()));
    }
}
