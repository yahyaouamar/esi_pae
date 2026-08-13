package be.esi.project.management.business;

import be.esi.project.management.db.ProjectDB;
import be.esi.project.management.model.Project;
import be.esi.project.management.model.Sprint;
import be.esi.project.management.model.Story;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import be.esi.project.management.db.StoryDB;

@Service
@Transactional
public class ProjectService {

    @Autowired
    private ProjectDB projectDB;

    @Autowired
    private StoryDB storyDB;

    public List<Project> getProjects() {
        return StreamSupport.stream(projectDB.findAll().spliterator(), false).collect(Collectors.toList());
    }

    public Project getProject(String name) {
        return projectDB.findById(name).orElse(null);
    }

    public List<Story> getStoriesByProjectName(String projectName) {
        // Fetch stories associated with the specified project name
        return storyDB.findBySprintProjectName(projectName);
    }

    public Sprint getLastSprint(Project project) {
        // Fetch the last sprint for the specified project
        return project.getSprintList().stream().max((s1, s2) -> s1.getNumber().compareTo(s2.getNumber())).orElse(null);
    }

    public List<ProjectInfo> getActiveProjectsByPrefix(String prefix) {
        return projectDB.findActiveProjectsByPrefix(prefix);
    }

}