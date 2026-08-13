package be.esi.pae.client;

import java.util.List;
import be.esi.pae.model.Course;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;

public class CourseClient {

    public static void main(String[] args) {
        CourseClient courseClient = new CourseClient();
        courseClient.getCoursesAndPrint();
    }

    public void getCoursesAndPrint() {
        // création d'une instance de RestTemplate
        RestTemplate restTemplate = new RestTemplate();

        // définissons l'URL du service web
        String apiUrl = "http://localhost:8080/api/courses"; // remplacer l'URL par l'URL réelle du service web

        // faisons appel au service web pour obtenir la liste des cours
        List<Course> courses = restTemplate.exchange(
            apiUrl,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Course>>() {}
        ).getBody();

        // affichons la liste des cours
        if (courses != null) {
        } else {
            System.out.println("Aucun cours trouvé.");
        }
    }
}