package be.esi.pae.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import be.esi.pae.model.Course;
import be.esi.pae.model.Student;
import be.esi.pae.repository.CoursDB;
import be.esi.pae.repository.StudentDB;

@Service
public class StudentCourseService {
    @Autowired
    private StudentDB studentRepository;
    @Autowired
    private CoursDB courseRepository;

    public void associateStudentWithCourse(String studentMatricule, String courseId) {
        Student student = studentRepository.findById(studentMatricule).orElse(null);
        Course course = courseRepository.findById(courseId).orElse(null);

        if (student != null && course != null) {
            student.getCourses().add(course);
            course.getStudents().add(student);

            studentRepository.save(student);
            courseRepository.save(course);
        }
    }
}