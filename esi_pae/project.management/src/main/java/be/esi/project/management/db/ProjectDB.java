package be.esi.project.management.db;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import be.esi.project.management.business.ProjectInfo;
import be.esi.project.management.model.Project;

public interface ProjectDB extends CrudRepository<Project, String> {

    @Query("SELECT new be.esi.project.management.business.ProjectInfo(p.name, COUNT(distinct s), COUNT(distinct st)) " +
            "FROM Project p " +
            "LEFT JOIN p.sprintList s " +
            "LEFT JOIN s.stories st " +
            "WHERE p.name LIKE :prefix% " +
            "GROUP BY p.id")
    List<ProjectInfo> findActiveProjectsByPrefix(@Param("prefix") String prefix);
}