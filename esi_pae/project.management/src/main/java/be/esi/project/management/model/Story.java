package be.esi.project.management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Story {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "story_seq_generator")
    @SequenceGenerator(name = "story_seq_generator", sequenceName = "story_seq", allocationSize = 1)
    @NotNull
    private Integer id;

    @NotBlank
    private String title;

    @Positive
    @NotNull
    private Integer estimate;

    @ManyToOne
    @JoinColumn(name = "sprint_id")
    private Sprint sprint;
}
