package com.praktikum.siakad.service;

import com.praktikum.siakad.model.CourseGrade;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator gradeCalculator = new GradeCalculator();

    // ---------- calculateGPA ----------
    @Test
    void testCalculateGPA_NormalList() {
        List<CourseGrade> grades = List.of(
                new CourseGrade("MK1", 3, 4.0),
                new CourseGrade("MK2", 2, 3.0)
        );
        double gpa = gradeCalculator.calculateGPA(grades);
        assertEquals(3.6, Math.round(gpa * 10.0) / 10.0);
    }

    @Test
    void testCalculateGPA_EmptyList() {
        double gpa = gradeCalculator.calculateGPA(List.of());
        assertEquals(0.0, gpa);
    }

    @Test
    void testCalculateGPA_NullList() {
        double gpa = gradeCalculator.calculateGPA(null);
        assertEquals(0.0, gpa);
    }

    @Test
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = List.of(new CourseGrade("MKX", 0, 4.0));
        double gpa = gradeCalculator.calculateGPA(grades);
        assertEquals(0.0, gpa);
    }

    // ---------- calculateMaxCredits ----------
    @Test
    void testCalculateMaxCredits_AllRanges() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.8)); // >= 3.75
        assertEquals(21, gradeCalculator.calculateMaxCredits(3.0)); // == 3.0
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.7)); // 2.5–2.99
        assertEquals(15, gradeCalculator.calculateMaxCredits(2.0)); // == 2.0
        assertEquals(12, gradeCalculator.calculateMaxCredits(1.9)); // < 2.0
    }

    @Test
    void testCalculateMaxCredits_BorderCases() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.75)); // batas atas
        assertEquals(21, gradeCalculator.calculateMaxCredits(3.01));
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.51));
        assertEquals(15, gradeCalculator.calculateMaxCredits(2.01));
        assertEquals(12, gradeCalculator.calculateMaxCredits(1.99));
    }

    // ---------- determineAcademicStatus ----------
    @Test
    void testDetermineAcademicStatus_CumLaude() {
        assertEquals("CUM LAUDE", gradeCalculator.determineAcademicStatus(3.8, 8));
    }

    @Test
    void testDetermineAcademicStatus_GoodStanding() {
        assertEquals("GOOD STANDING", gradeCalculator.determineAcademicStatus(3.1, 4));
    }

    @Test
    void testDetermineAcademicStatus_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.3, 5));
    }

    @Test
    void testDetermineAcademicStatus_Suspended() {
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.8, 6));
    }

    @Test
    void testDetermineAcademicStatus_AllBoundaries() {
        assertEquals("CUM LAUDE", gradeCalculator.determineAcademicStatus(3.75, 8));
        assertEquals("GOOD STANDING", gradeCalculator.determineAcademicStatus(3.00, 4));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.00, 3));
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.99, 2));
    }

    @Test
    void testCalculateGPA_InvalidLowGradePoint() {
        List<CourseGrade> grades = List.of(new CourseGrade("MK1", 3, -1.0));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_InvalidHighGradePoint() {
        List<CourseGrade> grades = List.of(new CourseGrade("MK2", 2, 4.5));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateGPA(grades));
    }

    @Test
    void testDetermineAcademicStatus_InvalidGPAHigh() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(4.5, 3));
    }

    @Test
    void testDetermineAcademicStatus_InvalidSemester() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(3.0, 0));
    }

    @Test
    void testCalculateMaxCredits_InvalidGPA() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateMaxCredits(-0.5));
    }

    @Test
    void testDetermineAcademicStatus_Semester1And2Boundaries() {
        // semester <= 2 dengan gpa di batas 2.0
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.0, 1));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(1.99, 2));
    }

    @Test
    void testDetermineAcademicStatus_Semester3And4AllBranches() {
        // ACTIVE karena gpa >= 2.25
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.25, 3));
        // PROBATION karena 2.0 <= gpa < 2.25
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.1, 4));
        // SUSPENDED karena gpa < 2.0
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.9, 3));
    }

    @Test
    void testDetermineAcademicStatus_Semester5PlusAllBranches() {
        // ACTIVE karena gpa >= 2.5
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.6, 5));
        // PROBATION karena 2.0 <= gpa < 2.5
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.2, 6));
        // SUSPENDED karena gpa < 2.0
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.8, 7));
    }

    @Test
    void testDetermineAcademicStatus_InvalidInputs() {
        // GPA di luar batas dan semester negatif
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(4.5, 2));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(-0.1, 3));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(3.0, 0));
    }

    @Test
    void testCalculateMaxCredits_AllThresholds() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.0));  // batas atas
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.5));  // batas tengah
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.0));  // batas bawah
        assertEquals(15, gradeCalculator.calculateMaxCredits(1.99)); // di bawah batas bawah
    }

    @Test
    void testCalculateMaxCredits_InvalidGPAValues() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateMaxCredits(-0.1));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateMaxCredits(4.5));
    }

}
