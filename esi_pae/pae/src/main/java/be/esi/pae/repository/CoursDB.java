package be.esi.pae.repository;

import be.esi.pae.model.Course;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface CoursDB extends CrudRepository<Course, String> {

    // liste des cours avec un nombre de crédits supérieur ou égal à une valeur donnée
    List<Course> findByEctsGreaterThanEqual(int ects);

    // liste des cours dont le nom contient un texte donné
    List<Course> findByLabelContaining(String texte);

}