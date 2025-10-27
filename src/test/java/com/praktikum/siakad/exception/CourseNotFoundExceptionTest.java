package com.praktikum.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        CourseNotFoundException ex = new CourseNotFoundException("Course not found");
        assertEquals("Course not found", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Root cause");
        CourseNotFoundException ex = new CourseNotFoundException("Course not found", cause);
        assertEquals("Course not found", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
