package be.esi.pae.web.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import be.esi.pae.model.Student;
import be.esi.pae.repository.StudentDB;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentRestController {

    @Autowired
    private StudentDB studentDB;

    @GetMapping
    public List<Student> getStudents() {
        Iterable<Student> studentIterable = studentDB.findAll();
        List<Student> studentList = new ArrayList<>();
        studentIterable.forEach(studentList::add);
        return studentList;
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable String id) {
        return studentDB.findById(id).orElse(null);
    }
}