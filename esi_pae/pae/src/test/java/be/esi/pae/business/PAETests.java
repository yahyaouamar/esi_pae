package be.esi.pae.business;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class PAETests {

    private PAE pae = new PAE();  // we create an instance of the PAE class

    @Test
    public void testGetCourses() {
        assertEquals(pae.getCourses(), "courses");
    }

    @Test
    public void testGetStudents() {
        assertEquals(pae.getStudents(), "students");
    }
}