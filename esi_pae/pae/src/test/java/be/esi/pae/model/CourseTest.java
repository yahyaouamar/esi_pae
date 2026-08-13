package be.esi.pae.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import be.esi.pae.BeanValidationUtil;
import org.junit.runner.RunWith;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@RunWith(SpringRunner.class)
@DataJpaTest
@EntityScan(basePackages = "be.esi.pae.model")
public class CourseTest {

    @Autowired
    private BeanValidationUtil<Course> validator;

    @Test
    public void testIdNotBlank() {
        Course course = new Course();
        course.setId("");
        validator.assertHasError(course, "id", NotBlank.class);
    }

    @Test
    public void testLabelNotBlank() {
        Course course = new Course();
        course.setLabel("");
        validator.assertHasError(course, "label", NotBlank.class);
    }

    @Test
    public void testEctsPositive() {
        Course course = new Course();
        course.setEcts(-1);
        validator.assertHasError(course, "ects", Positive.class);
    }

    @Test
    public void testStudentsNotValid() {
        Course course = new Course();
        course.setStudents(null);
        validator.assertHasError(course, "students", NotBlank.class);
    }

    @Test
    public void testToString() {
        Course course = new Course();
        course.setId("1");
        course.setLabel("test");
        course.setEcts(2);

        // Mock students list for the test
        List<Student> students = new ArrayList<>();
        students.add(new Student());
        course.setStudents(students);

        String result = course.toString();

        // Adjust the assertion based on the expected format of toString()
        assertTrue(result.contains("Course [id=1, label=test, ects=2, students=1]"));
    }

}