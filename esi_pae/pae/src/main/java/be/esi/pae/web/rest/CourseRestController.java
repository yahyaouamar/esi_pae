package be.esi.pae.web.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import be.esi.pae.model.Course;
import be.esi.pae.repository.CoursDB;
import java.util.List;
import be.esi.pae.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseRestController {

    @Autowired
    private CoursDB coursDB;

    @Autowired
    private CourseService coursService;

    @GetMapping
    public List<Course> getCourses() {
        return coursService.getCourses();
    }
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable String id) {
        return coursDB.findById(id).orElse(null);
    }

}