package be.esi.pae.web.controller;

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
import be.esi.pae.model.Course;
import be.esi.pae.model.Student;
import be.esi.pae.repository.CoursDB;
import be.esi.pae.repository.StudentDB;
import be.esi.pae.service.StudentCourseService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Controller
@lombok.extern.slf4j.Slf4j
@Service
public class CourseController {

    @Autowired
    private CoursDB coursDB;

    @Autowired
    private StudentDB studentDB;

    @Autowired
    private StudentCourseService studentCourseService;

    @GetMapping("/courses")
    public String courses(Model model) {
        // retrieve the list of courses from the database
        List<Course> courses = StreamSupport.stream(coursDB.findAll().spliterator(), false)
                .collect(Collectors.toList());

        // add the list of courses to the model for availability in the view
        model.addAttribute("courses", courses);

        // add an empty course to the model for the add form
        model.addAttribute("newCourse", new Course());

        return "cours";
    }

    @GetMapping("/courses/{id}")
    public String courseDetails(@PathVariable String id, Model model) {
        // retrieve the course from the database
        Course course = coursDB.findById(id).orElse(null);
        System.out.println("students: " + course.getStudents());

        // add the course details to the model
        model.addAttribute("course", course);

        model.addAttribute("students", course.getStudents());

        return "cours_details";
    }

    @PostMapping("/courses/{id}/register")
    public String registerStudent(@PathVariable String id, @RequestParam String studentNumber) {
        // retrieve the course from the database
        Course course = coursDB.findById(id).orElse(null);

        // find a student by the number
        Student student = studentDB.findById(studentNumber).orElse(null);

        // add the student to the course
        course.getStudents().add(student);

        // save the updated course
        coursDB.save(course);

        // redirect back to the same course details page
        return "redirect:/courses/{id}";
    }

    @PostMapping("/courses") // Use the same route for form submission and initial page rendering
    public String addCourse(@ModelAttribute("newCourse") @Valid Course newCourse, BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            // If there are validation errors, return to the "cours" page
            model.addAttribute("courses", getInitialCourseList()); // Add the list of courses to the model
            return "cours";
        }

        // Process the valid form submission and add the course to the list
        List<Course> courses = getCourseListFromModel(model);
        courses.add(newCourse);

        // Log the new course
        log.info("Nouveau cours ajouté : Sigle={}, Titre={}, ECTS={}", newCourse.getId(), newCourse.getLabel(),
                newCourse.getEcts());

        // Create an instance of the CoursDB class
        coursDB.save(newCourse); // Save the new course in the database
        return "redirect:/courses"; // Redirect to the page listing courses
    }

    private List<Course> getInitialCourseList() {
        List<Course> courses = new ArrayList<>();
        // Initialize the list with some courses
        courses.add(new Course("INT1", "Introductions", 10, null));
        courses.add(new Course("MAT1", "Mathématiques II", 3, null));
        courses.add(new Course("CAI1", "Anglais I", 2, null));
        courses.add(new Course("DEV1", "Développement I", 10, null));
        courses.add(new Course("DEV2", "Développement II", 10, null));
        courses.add(new Course("WEBG2", "Développement web I", 5, null));
        return courses;
    }

    @PostMapping("/associateCourseWithStudent")
    public String associateCourseWithStudent(@RequestParam("courseId") String courseId,
            @RequestParam("studentMatricule") String studentMatricule) {
        studentCourseService.associateStudentWithCourse(studentMatricule, courseId);
        return "redirect:/courses";
    }    

    public List<Course> getCourseListFromModel(Model model) {
        List<Course> courses = (List<Course>) model.getAttribute("courses");
        if (courses == null) {
            courses = new ArrayList<>();
        }
        return courses;
    }

}