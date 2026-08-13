package be.esi.project.management.business;

public class ProjectInfo {

    private String projectName;
    private Long numberOfSprints;
    private Long numberOfStories;

    public ProjectInfo(String projectName, Long numberOfSprints, Long numberOfStories) {
        this.projectName = projectName;
        this.numberOfSprints = numberOfSprints;
        this.numberOfStories = numberOfStories;
    }

    // Ajoutez les getters nécessaires
    public String getProjectName() {
        return projectName;
    }

    public Long getNumberOfSprints() {
        return numberOfSprints;
    }

    public Long getNumberOfStories() {
        return numberOfStories;
    }
}
