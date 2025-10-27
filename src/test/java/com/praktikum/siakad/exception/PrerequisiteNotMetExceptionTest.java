package com.praktikum.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrerequisiteNotMetExceptionTest {

    @Test
    void testConstructorWithMessage() {
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Prerequisite not met");
        assertEquals("Prerequisite not met", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Root cause");
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Prerequisite not met", cause);
        assertEquals("Prerequisite not met", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
