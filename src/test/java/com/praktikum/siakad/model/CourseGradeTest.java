package com.praktikum.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseGradeTest {

    @Test
    void testConstructorAndGetters() {
        CourseGrade grade = new CourseGrade("CS101", 3, 3.5);
        assertEquals("CS101", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(3.5, grade.getGradePoint(), 0.01);
    }

    @Test
    void testSettersAndGetters() {
        CourseGrade g = new CourseGrade();
        g.setCourseCode("CS102");
        g.setCredits(4);
        g.setGradePoint(3.9);

        assertEquals("CS102", g.getCourseCode());
        assertEquals(4, g.getCredits());
        assertEquals(3.9, g.getGradePoint(), 0.01);
    }
}
