package be.esi.project.management.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import be.esi.project.management.business.ProjectInfo;
import be.esi.project.management.business.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectRestController {

    @Autowired
    private ProjectService projectService;

    // ex : /api/projects?prefix=Stratego
    @GetMapping
    public List<ProjectInfo> getActiveProjectsByPrefix(@RequestParam String prefix) {
        return projectService.getActiveProjectsByPrefix(prefix);
    }

}