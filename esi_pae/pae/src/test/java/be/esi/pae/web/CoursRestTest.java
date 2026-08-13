package be.esi.pae.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import be.esi.pae.model.Course;
import be.esi.pae.repository.CoursDB;
import be.esi.pae.service.CourseService;
import be.esi.pae.web.rest.CourseRestController;

@WebMvcTest(CourseRestController.class)
public class CoursRestTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private CourseService coursService;

    @MockBean // add this line to mock CoursDB
    private CoursDB coursDB;

    @Test
    public void testGetCourses() throws Exception {
        List<Course> mockCourseList = Arrays.asList(
                new Course("INT1", "Introductions", 10, null),
                new Course("MAT1", "Mathématiques II", 3, null),
                new Course("CAI1", "Anglais I", 2, null),
                new Course("DEV1", "Développement I", 10, null),
                new Course("DEV2", "Développement II", 10, null),
                new Course("WEBG2", "Développement web I", 5, null));
        Mockito.when(coursService.getCourses()).thenReturn(mockCourseList);

        mvc.perform(get("/api/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].label").value("Introductions"))
                .andExpect(jsonPath("$[0].ects").value(10))
                .andExpect(jsonPath("$[1].id").value("MAT1"))
                .andExpect(jsonPath("$[1].label").value("Mathématiques II"))
                .andExpect(jsonPath("$[1].ects").value(3))
                .andExpect(jsonPath("$[2].id").value("CAI1"))
                .andExpect(jsonPath("$[2].label").value("Anglais I"))
                .andExpect(jsonPath("$[2].ects").value(2))
                .andExpect(jsonPath("$[3].id").value("DEV1"))
                .andExpect(jsonPath("$[3].label").value("Développement I"))
                .andExpect(jsonPath("$[3].ects").value(10))
                .andExpect(jsonPath("$[4].id").value("DEV2"))
                .andExpect(jsonPath("$[4].label").value("Développement II"))
                .andExpect(jsonPath("$[4].ects").value(10))
                .andExpect(jsonPath("$[5].id").value("WEBG2"))
                .andExpect(jsonPath("$[5].label").value("Développement web I"))
                .andExpect(jsonPath("$[5].ects").value(5));
    }

}