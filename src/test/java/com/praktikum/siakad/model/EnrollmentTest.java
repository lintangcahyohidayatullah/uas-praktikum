package com.praktikum.siakad.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    @Test
    void testEnrollmentConstructorAndGetters() {
        LocalDateTime date = LocalDateTime.now();
        Enrollment e = new Enrollment("E001", "S001", "CS101", date, "APPROVED");

        assertEquals("E001", e.getEnrollmentId());
        assertEquals("S001", e.getStudentId());
        assertEquals("CS101", e.getCourseCode());
        assertEquals(date, e.getEnrollmentDate());
        assertEquals("APPROVED", e.getStatus());
    }

    @Test
    void testSettersAndGetters() {
        Enrollment e = new Enrollment();
        LocalDateTime now = LocalDateTime.now();
        e.setEnrollmentId("E002");
        e.setStudentId("S002");
        e.setCourseCode("BD101");
        e.setEnrollmentDate(now);
        e.setStatus("PENDING");

        assertEquals("E002", e.getEnrollmentId());
        assertEquals("S002", e.getStudentId());
        assertEquals("BD101", e.getCourseCode());
        assertEquals(now, e.getEnrollmentDate());
        assertEquals("PENDING", e.getStatus());
    }
}
