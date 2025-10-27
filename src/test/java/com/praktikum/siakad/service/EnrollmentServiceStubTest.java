package com.praktikum.siakad.service;

import com.praktikum.siakad.model.Course;
import com.praktikum.siakad.model.Student;
import com.praktikum.siakad.repository.CourseRepository;
import com.praktikum.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentServiceStubTest {

    private EnrollmentService service;

    @BeforeEach
    void setup() {
        StudentRepository studentRepo = new StudentRepository() {
            @Override public Student findById(String id) {
                return new Student("S01", "Budi", "budi@mail.com", "TI", 3, 2.8, "ACTIVE");
            }
            @Override public void update(Student student) {}
            @Override public java.util.List<Course> getCompletedCourses(String id) { return null; }
        };

        CourseRepository courseRepo = new CourseRepository() {
            @Override public Course findByCourseCode(String code) {
                return new Course("IF101", "Algoritma", 3, 30, 10, "Dosen A");
            }
            @Override public void update(Course course) {}
            @Override public boolean isPrerequisiteMet(String sid, String cid) { return true; }
        };

        NotificationService notif = new NotificationService() {
            @Override public void sendEmail(String email, String subject, String msg) {}
            @Override public void sendSMS(String phone, String msg) {}
        };

        GradeCalculator calc = new GradeCalculator();

        service = new EnrollmentService(studentRepo, courseRepo, notif, calc);
    }

    @Test
    void testValidateCreditLimit_WithinLimit() {
        boolean valid = service.validateCreditLimit("S01", 20);
        assertTrue(valid);
    }

    @Test
    void testValidateCreditLimit_ExceedLimit() {
        boolean valid = service.validateCreditLimit("S01", 25);
        assertFalse(valid);
    }

    @Test
    void testDropCourse_Success() {
        assertDoesNotThrow(() -> service.dropCourse("S01", "IF101"));
    }
}
