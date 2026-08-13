package be.esi.project.management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Sprint {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sprint_seq_generator")
    @SequenceGenerator(name = "sprint_seq_generator", sequenceName = "sprint_seq", allocationSize = 1)
    @NotBlank
    private Integer id;

    @Positive
    private Integer number;

    @Positive
    private Integer days;

    @ManyToOne
    private Project project;

    @OneToMany(mappedBy = "sprint")
    private List<Story> stories;

}