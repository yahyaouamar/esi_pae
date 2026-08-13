package be.esi.pae.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Course {
    @Id
    @NotBlank(message = "ne peut pas être vide")
    private String id;
    @NotBlank(message = "ne peut pas être vide")
    private String label;
    @Positive(message = "doit être strictement positif")
    private int ects;

    // propriété pour représenter la liste des étudiants
    // @ManyToMany(mappedBy = "courses", fetch = jakarta.persistence.FetchType.LAZY)
    @ManyToMany(mappedBy = "courses", fetch = FetchType.EAGER)
    @JsonBackReference
    private List<Student> students;    

    // getters et setters pour la propriété "students"
    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return "Course [id=" + id + ", label=" + label + ", ects=" + ects + ", students=" + (students != null ? students.size() : 0) + "]";
    }
    
}
