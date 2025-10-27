package com.praktikum.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        StudentNotFoundException ex = new StudentNotFoundException("Student not found");
        assertEquals("Student not found", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Root cause");
        StudentNotFoundException ex = new StudentNotFoundException("Student not found", cause);
        assertEquals("Student not found", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
