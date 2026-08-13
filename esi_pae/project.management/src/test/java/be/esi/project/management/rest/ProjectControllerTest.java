package be.esi.project.management.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ProjectControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testProjectDetailsPage() {
        // Assuming "Stratego" is a project name in the database
        String projectName = "Stratego";

        // Make a GET request to the project details endpoint
        ResponseEntity<String> response = restTemplate.getForEntity("/projects/" + projectName, String.class);

        // Print the response body for debugging
        System.out.println("Response Body: " + response.getBody());

        // Assert that the HTTP status code is OK (200)
        assertEquals(200, response.getStatusCodeValue());

        // Assert that the response body contains the expected project title
        assertTrue(response.getBody().contains("<h3>Détails du projet Stratego</h3>"));

        // Assert that the response body contains the expected first story details
        assertTrue(response.getBody().contains("<div class=\"story\">"));
        assertTrue(response.getBody().contains("<th th:text=\"#{stories.table.header.title}\">Titre</th>"));
        assertTrue(response.getBody().contains("<th th:text=\"#{stories.table.header.sprint}\">Sprint</th>"));
        assertTrue(response.getBody().contains("<th th:text=\"#{stories.table.header.points}\">Points</th>"));
        // Add more assertions based on the structure of your HTML content
    }
}