package be.esi.pae.repository;

import be.esi.pae.model.Student;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface StudentDB extends CrudRepository<Student, String> {

    @Query("SELECT s.nom FROM Student s")
    List<String> getStudentNames();

    @Query("SELECT s.matricule, s.nom FROM Student s")
    List<Object[]> getStudentIdAndNames();

    @Query("SELECT s.nom, SUM(c.ects) FROM Student s JOIN s.courses c GROUP BY s.nom")
    List<Object[]> getStudentNamesAndTotalEcts();

}