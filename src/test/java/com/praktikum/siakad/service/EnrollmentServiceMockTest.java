package com.praktikum.siakad.service;

import com.praktikum.siakad.exception.*;
import com.praktikum.siakad.model.Course;
import com.praktikum.siakad.model.Student;
import com.praktikum.siakad.repository.CourseRepository;
import com.praktikum.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EnrollmentServiceMockTest {

    @Mock private StudentRepository studentRepo;
    @Mock private CourseRepository courseRepo;
    @Mock private NotificationService notifService;
    @Mock private GradeCalculator gradeCalc;

    @InjectMocks private EnrollmentService enrollmentService;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testEnrollCourse_Success() {
        Student student = new Student("S01", "Budi", "budi@mail.com", "TI", 3, 2.8, "ACTIVE");
        Course course = new Course("IF101", "Algoritma", 3, 30, 10, "Dosen A");

        when(studentRepo.findById("S01")).thenReturn(student);
        when(courseRepo.findByCourseCode("IF101")).thenReturn(course);
        when(courseRepo.isPrerequisiteMet("S01", "IF101")).thenReturn(true);

        var result = enrollmentService.enrollCourse("S01", "IF101");

        assertEquals("IF101", result.getCourseCode());
        verify(notifService).sendEmail(eq("budi@mail.com"), anyString(), contains("Algoritma"));
        verify(courseRepo).update(any(Course.class));
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepo.findById("S99")).thenReturn(null);
        assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.enrollCourse("S99", "IF101"));
    }

    @Test
    void testEnrollCourse_SuspendedStudent() {
        when(studentRepo.findById("S01")).thenReturn(new Student("S01", "Ani", "ani@mail.com", "TI", 4, 2.8, "SUSPENDED"));
        assertThrows(EnrollmentException.class, () -> enrollmentService.enrollCourse("S01", "IF101"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        Student student = new Student("S01", "Budi", "budi@mail.com", "TI", 3, 2.8, "ACTIVE");
        Course course = new Course("IF101", "Algoritma", 3, 30, 30, "Dosen A");
        when(studentRepo.findById("S01")).thenReturn(student);
        when(courseRepo.findByCourseCode("IF101")).thenReturn(course);
        assertThrows(CourseFullException.class, () -> enrollmentService.enrollCourse("S01", "IF101"));
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        Student student = new Student("S01", "Budi", "budi@mail.com", "TI", 3, 2.8, "ACTIVE");
        Course course = new Course("IF101", "Algoritma", 3, 30, 20, "Dosen A");
        when(studentRepo.findById("S01")).thenReturn(student);
        when(courseRepo.findByCourseCode("IF101")).thenReturn(course);
        when(courseRepo.isPrerequisiteMet("S01", "IF101")).thenReturn(false);
        assertThrows(PrerequisiteNotMetException.class, () -> enrollmentService.enrollCourse("S01", "IF101"));
    }
}
