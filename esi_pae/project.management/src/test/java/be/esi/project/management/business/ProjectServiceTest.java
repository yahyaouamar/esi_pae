package be.esi.project.management.business;

import be.esi.project.management.model.Story;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class ProjectServiceTest {

    @Autowired
    private ProjectService projectService;

    @Test
    public void testGetStoriesByProjectName() {
        // Assuming "Stratego" is a project name in your database
        String projectName = "Stratego";

        // Call the method to get stories by project name
        List<Story> stories = projectService.getStoriesByProjectName(projectName);

        // Assert that the result is not null
        assertNotNull(stories);

        // Assert that the number of stories retrieved matches your expectations
        // This number may need to be adjusted based on your test data
        assertEquals(7, stories.size());

        // You can add more specific assertions based on the actual content of the stories if needed
        // For example, check if the titles or estimates are as expected
    }
}