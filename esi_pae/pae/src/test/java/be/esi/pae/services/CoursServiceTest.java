package be.esi.pae.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import be.esi.pae.repository.CoursDB;
import be.esi.pae.service.CourseService;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CoursServiceTest {

    @Autowired
    private CourseService courseService;

    @MockBean
    private CoursDB coursRepository;

    @Test
    public void testGetCourses() {
        assertEquals(courseService.getCourses().size(), 0);
    }
}