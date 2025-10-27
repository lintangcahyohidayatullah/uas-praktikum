package com.praktikum.siakad.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testCourseConstructorAndGetters() {
        Course course = new Course("CS101", "Pemrograman Java", 3, 30, 25, "Budi");
        assertEquals("CS101", course.getCourseCode());
        assertEquals("Pemrograman Java", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(30, course.getCapacity());
        assertEquals(25, course.getEnrolledCount());
        assertEquals("Budi", course.getLecturer());
    }

    @Test
    void testSettersAndGetters() {
        Course course = new Course();
        course.setCourseCode("CS102");
        course.setCourseName("Basis Data");
        course.setCredits(4);
        course.setCapacity(40);
        course.setLecturer("Ani");
        course.setEnrolledCount(35);

        List<String> pre = new ArrayList<>();
        pre.add("CS101");
        course.setPrerequisites(pre);

        assertEquals("CS102", course.getCourseCode());
        assertEquals("Basis Data", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(35, course.getEnrolledCount());
        assertEquals("Ani", course.getLecturer());
        assertEquals(pre, course.getPrerequisites());
    }

    @Test
    void testAddPrerequisiteWhenNull() {
        Course course = new Course();
        // prerequisites awalnya null, akan diinisialisasi di dalam method
        course.addPrerequisite("CS101");
        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().contains("CS101"));
    }

    @Test
    void testAddPrerequisiteWhenNotNull() {
        Course course = new Course();
        List<String> existing = new ArrayList<>();
        existing.add("CS100");
        course.setPrerequisites(existing);

        course.addPrerequisite("CS102");
        assertEquals(2, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS100"));
        assertTrue(course.getPrerequisites().contains("CS102"));
    }

    @Test
    void testAddPrerequisiteExplicitNull() {
        Course course = new Course();
        course.setPrerequisites(null); // paksa null supaya masuk ke cabang true
        course.addPrerequisite("CS200");
        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().contains("CS200"));
    }

}
