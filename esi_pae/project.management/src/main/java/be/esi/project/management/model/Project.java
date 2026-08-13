package be.esi.project.management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Project {
    @Id
    @NotBlank
    private String name;

    private Boolean active;

    @OneToMany(mappedBy = "project")
    @JsonBackReference
    private List<Sprint> sprintList;

    // getter pour la propriété "sprintList"
    public List<Sprint> getSprintList() {
        return sprintList;
    }

    public boolean isClosed() {
        return !active;
    }

}