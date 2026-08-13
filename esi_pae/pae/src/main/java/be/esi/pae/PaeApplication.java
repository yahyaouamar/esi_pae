package be.esi.pae;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaeApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(PaeApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // test de la première requête
        // List<Course> coursesWithMinEcts = coursDB.findByEctsGreaterThanEqual(5);
        // System.out.println("Cours avec un nombre de crédits supérieur ou égal à 5 : "
        // + coursesWithMinEcts);

        // test de la deuxième requête
        // List<Course> coursesWithText = coursDB.findByLabelContaining("Dév");
        // System.out.println("Cours dont le nom contient 'Dév' : " + coursesWithText);

        // test de la troisième requête
        // List<String> studentNames = studentDB.getStudentNames();
        // System.out.println("Noms des étudiants : " + studentNames);

        // test de la quatrième requête
        // List<Object[]> studentIdAndNames = studentDB.getStudentIdAndNames();
        // System.out.println("Id et noms des étudiants : ");
        // for (Object[] studentData : studentIdAndNames) {
        // // assume the first element is the student ID and the second is the student
        // name
        // System.out.println("[" + studentData[0] + ", " + studentData[1] + "]");
        // }

        // test de la cinquième requête
        // List<Object[]> studentNamesAndTotalEcts =
        // studentDB.getStudentNamesAndTotalEcts();
        // System.out.println("Noms des étudiants et total d'ECTS : ");
        // for (Object[] studentData : studentNamesAndTotalEcts) {
        // System.out.println("[" + studentData[0] + ", " + studentData[1] + "]");
        // }

        // test de la sixième requête
    }
}
