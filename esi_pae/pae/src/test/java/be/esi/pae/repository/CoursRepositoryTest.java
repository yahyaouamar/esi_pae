package be.esi.pae.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import be.esi.pae.model.Course;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

@DataJpaTest
public class CoursRepositoryTest {

    @Autowired
    private CoursDB coursRepository;

    @Test
    public void findByEctsGreaterThanEqual() {
        List<Course> cours = coursRepository.findByEctsGreaterThanEqual(4);
        assertEquals(4, cours.size());
    }

    @Test
    public void findByLabelContaining() {
        List<Course> cours = coursRepository.findByLabelContaining("Développement");
        assertEquals(3, cours.size());
    }

}