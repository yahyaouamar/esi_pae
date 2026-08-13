package be.esi.pae.model;

import jakarta.validation.constraints.NotBlank;
import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import be.esi.pae.BeanValidationUtil;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class StudentTest {

    @Autowired
    private BeanValidationUtil<Student> validator;

    @Test
    void testNomNotBlank() {
        Student student = Student.builder().nom("").build();
        validator.assertHasError(student, "nom", NotBlank.class);
    }

    @Test
    void testNomSize() {
        Student student = Student.builder().nom("A").build();
        validator.assertIsValid(student);
    }

    @Test
    public void testCourses() {
        Student student = new Student();

        // creating a list of courses for testing
        List<Course> courses = new ArrayList<>();
        List<Student> students = new ArrayList<>();
        Course course1 = new Course("INT1", "Introductions", 10, students);
        Course course2 = new Course("MAT1", "Mathématiques II", 3, students);
        courses.add(course1);
        courses.add(course2);

        // setting the 'courses' property
        student.setCourses(courses);

        // checking if the 'courses' property is properly set
        assertEquals(courses, student.getCourses());
    }

}