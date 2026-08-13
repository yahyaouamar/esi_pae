package be.esi.pae.client;

import java.util.List;
import be.esi.pae.model.Student;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;

public class StudentClient {

    public static void main(String[] args) {
        StudentClient studentClient = new StudentClient();
        studentClient.getStudentsAndPrint();
    }

    public void getStudentsAndPrint() {
        // création d'une instance de RestTemplate
        RestTemplate restTemplate = new RestTemplate();

        // définissons l'URL du service web
        String apiUrl = "http://localhost:8080/api/students"; // remplacer l'URL par l'URL réelle du service web

        // faisons appel au service web pour obtenir la liste des cours
        List<Student> students = restTemplate.exchange(
            apiUrl,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Student>>() {}
        ).getBody();

        // affichons la liste des cours
        if (students != null) {
        } else {
            System.out.println("Aucun étudiant trouvé.");
        }
    }
}