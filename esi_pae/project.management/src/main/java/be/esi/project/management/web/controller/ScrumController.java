package be.esi.project.management.web.controller;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import be.esi.project.management.business.ProjectService;
import be.esi.project.management.db.StoryDB;
import be.esi.project.management.model.Project;
import be.esi.project.management.model.Sprint;
import be.esi.project.management.model.Story;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ScrumController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private StoryDB storyDB;

    @GetMapping("/")
    public String projects(Model model) {
        List<Project> projects = projectService.getProjects();
        model.addAttribute("projects", projects);
        return "projects";
    }

    @GetMapping("/{name}")
    public String projectDetails(@PathVariable String name, Model model) {
        // retrieve the project from the database
        Project project = projectService.getProject(name);

        // add the project details to the model
        model.addAttribute("project", project);

        // fetch stories for the given project
        List<Story> stories = projectService.getStoriesByProjectName(name);
        model.addAttribute("stories", stories);

        // Check if the project is closed
        if (project.isClosed()) {
            model.addAttribute("closed", true);
        } else {
            model.addAttribute("closed", false);
        }

        return "project_details";
    }

    @GetMapping("/{name}/add-story")
    public String addStoryForm(@PathVariable String name, Model model) {
        // retrieve the project from the database
        Project project = projectService.getProject(name);

        // Check if the project is closed
        if (project.isClosed()) {
            // If the project is closed, prevent adding a new story
            return "redirect:/{name}";
        }

        // Add the project details to the model
        model.addAttribute("project", project);

        // Assuming you have a method to get the last sprint of the project
        Sprint lastSprint = projectService.getLastSprint(project);
        model.addAttribute("lastSprint", lastSprint);

        // Create a new story object
        Story newStory = new Story();
        model.addAttribute("newStory", newStory);

        return "add_story_form";
    }

    @PostMapping("/{name}/add-story")
    public String addStory(@PathVariable String name, @ModelAttribute("newStory") @Valid Story newStory,
            BindingResult bindingResult, Model model) {

        // Retrieve the project from the database
        Project project = projectService.getProject(name);

        // Check if the project is closed
        if (project.isClosed()) {
            // If the project is closed, prevent adding a new story
            return "redirect:/{name}";
        }

        // Validate the form submission
        if (bindingResult.hasErrors()) {
            // If there are validation errors, return to the add-story form
            return "add_story_form";
        }

        // Assuming you have a method to get the last sprint of the project
        Sprint lastSprint = projectService.getLastSprint(project);

        // Check if the story's sprint is the last sprint of the project
        if (newStory.getSprint().equals(lastSprint)) {
            // Process the valid form submission and add the story to the list
            List<Story> stories = projectService.getStoriesByProjectName(name);
            stories.add(newStory);

            // Save the new story in the database
            storyDB.save(newStory);

            // Redirect to the page listing stories
            return "redirect:/{name}";
        } else {
            // If the story's sprint is not the last sprint, return to the add-story form
            // with an error message
            model.addAttribute("sprintError", true);
            return "add_story_form";
        }
    }
}