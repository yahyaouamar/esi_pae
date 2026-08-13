package be.esi.pae.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

@DataJpaTest
public class StudentRepositoryTest {

    @Autowired
    private StudentDB studentRepository;

    @Test
    public void testGetStudentsNames() {
        List<String> studentNames = studentRepository.getStudentNames();
        assertEquals(7, studentNames.size());
    }

    @Test
    public void testGetStudentIdAndNames() {
        List<Object[]> studentIdAndNames = studentRepository.getStudentIdAndNames();
        assertEquals(7, studentIdAndNames.size());
    }

    @Test
    public void testGetStudentNamesAndTotalEcts() {
        List<Object[]> studentNamesAndTotalEcts = studentRepository.getStudentNamesAndTotalEcts();
        assertEquals(1, studentNamesAndTotalEcts.size());
    }

}