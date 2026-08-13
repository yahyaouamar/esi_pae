package be.esi.project.management.db;

import be.esi.project.management.model.Story;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface StoryDB extends CrudRepository<Story, Long> {

    // Query to fetch stories based on project name
    @Query("SELECT s FROM Story s WHERE s.sprint.project.name = :projectName")
    List<Story> findBySprintProjectName(@Param("projectName") String projectName);
}