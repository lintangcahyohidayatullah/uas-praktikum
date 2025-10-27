package com.praktikum.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testStudentConstructorAndGetters() {
        Student s = new Student("S001", "Andi", "andi@mail.com", "TI", 4, 3.5, "ACTIVE");
        assertEquals("S001", s.getStudentId());
        assertEquals("Andi", s.getName());
        assertEquals("andi@mail.com", s.getEmail());
        assertEquals("TI", s.getMajor());
        assertEquals(4, s.getSemester());
        assertEquals(3.5, s.getGpa(), 0.01);
        assertEquals("ACTIVE", s.getAcademicStatus());
    }

    @Test
    void testSettersAndGetters() {
        Student s = new Student();
        s.setStudentId("S002");
        s.setName("Budi");
        s.setEmail("budi@mail.com");
        s.setMajor("MI");
        s.setSemester(3);
        s.setGpa(3.8);
        s.setAcademicStatus("PROBATION");

        assertEquals("S002", s.getStudentId());
        assertEquals("Budi", s.getName());
        assertEquals("budi@mail.com", s.getEmail());
        assertEquals("MI", s.getMajor());
        assertEquals(3, s.getSemester());
        assertEquals(3.8, s.getGpa(), 0.01);
        assertEquals("PROBATION", s.getAcademicStatus());
    }
}
