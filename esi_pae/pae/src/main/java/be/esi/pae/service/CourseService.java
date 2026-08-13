package be.esi.pae.service;

import be.esi.pae.model.Course;
import be.esi.pae.repository.CoursDB;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CoursDB coursDB;

    public List<Course> getCourses() {
        return StreamSupport.stream(coursDB.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    public void printCoursesAndStudents() {
        List<Course> courses = getCourses();
        for (Course course : courses) {
            System.out.println(course.toString());
        }
    }
}
