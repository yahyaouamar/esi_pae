package be.esi.pae.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import be.esi.pae.enumeration.Genre;
import be.esi.pae.enumeration.Section;
import be.esi.pae.model.Course;
import be.esi.pae.model.Student;
import be.esi.pae.repository.StudentDB;
import be.esi.pae.service.StudentCourseService;
import jakarta.validation.Valid;

import org.springframework.validation.BindingResult;

@Controller
@lombok.extern.slf4j.Slf4j
@Service
public class StudentController {

    @Autowired
    private StudentDB studentDB;

    @Autowired
    private StudentCourseService studentCourseService;

    @GetMapping("/students")
    public String students(Model model) {
        // Retrieve the list of students from the database
        List<Student> students = StreamSupport.stream(studentDB.findAll().spliterator(), false)
                .collect(Collectors.toList());

        // Add the list of students to the model for availability in the view
        model.addAttribute("students", students);

        // Add an empty student to the model for the add form
        model.addAttribute("newStudent", new Student());

        return "student";
    }

    @PostMapping("/students") // Use the same route for form submission and initial page rendering
    public String addStudent(@ModelAttribute("newStudent") @Valid Student newStudent, BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            // If there are validation errors, return to the "student" page
            model.addAttribute("students", getInitialStudentList()); // Add the list of students to the model
            return "student";
        }

        // Process the valid form submission and add the student to the list
        List<Student> students = getStudentListFromModel(model);
        students.add(newStudent);

        // Log the new student
        log.info("Nouveau student ajouté : Matricule={}, Nom={}, Genre={}, Section={}", newStudent.getMatricule(),
                newStudent.getNom(), newStudent.getGenre(), newStudent.getSection());

        // Create an instance of the StudentDB class
        studentDB.save(newStudent); // Save the new student in the database
        return "redirect:/students"; // Redirect to the page listing students
    }

    private List<Student> getInitialStudentList() {
        List<Student> students = new ArrayList<>();
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("1", "Mathématiques", 5, students));
        // Initialize the list with some students
        students.add(new Student(6, "Dracaufeu", Genre.M, Section.GESTION, courses));
        students.add(new Student(19, "Ratata", Genre.M, Section.GESTION, courses));
        students.add(new Student(25, "Pikachu", Genre.F, Section.GESTION, courses));
        students.add(new Student(39, "Roudoudou", Genre.F, Section.INDUSTRIELLE, courses));
        students.add(new Student(309, "Dynavolt", Genre.M, Section.INDUSTRIELLE, courses));
        students.add(new Student(378, "Regice", Genre.M, Section.RÉSEAU, courses));
        students.add(new Student(391, "fddfds", Genre.F, Section.INDUSTRIELLE, courses));
        return students;
    }

    @PostMapping("/associateStudentWithCourse")
    public String associateStudentWithCourse(@RequestParam("studentMatricule") int studentMatricule,
            @RequestParam("courseId") String courseId) {
        studentCourseService.associateStudentWithCourse(Integer.toString(studentMatricule), courseId);
        return "redirect:/students"; // Redirigez vers la page listant les étudiants
    }

    @GetMapping("/students/{matricule}")
    public String studentDetails(@PathVariable String matricule, Model model) {
        // Retrieve the student from the database
        Student student = studentDB.findById(matricule).orElse(null);

        model.addAttribute(matricule, student);

        // Add the student details to the model
        model.addAttribute("student", student);

        model.addAttribute("courses", student.getCourses());

        return "student_details";
    }

    public List<Student> getStudentListFromModel(Model model) {
        List<Student> students = (List<Student>) model.getAttribute("students");
        if (students == null) {
            students = new ArrayList<>();
        }
        return students;
    }

}