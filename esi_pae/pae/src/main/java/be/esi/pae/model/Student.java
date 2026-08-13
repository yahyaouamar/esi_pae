package be.esi.pae.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonBackReference;
import be.esi.pae.enumeration.Genre;
import be.esi.pae.enumeration.Section;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.EnumType;
import jakarta.persistence.JoinColumn;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int matricule;
    @NotBlank(message = "ne peut pas être vide")
    private String nom;
    @Enumerated(EnumType.ORDINAL)
    private Genre genre;
    @Enumerated(EnumType.ORDINAL)
    private Section section;

    // propriété pour représenter la liste des cours
    @ManyToMany
    @JoinTable(name = "student_course", joinColumns = @JoinColumn(name = "student_matricule"), inverseJoinColumns = @JoinColumn(name = "course_id"))
    @JsonBackReference
    private List<Course> courses;

    // getters et setters pour la propriété "courses"
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

}
