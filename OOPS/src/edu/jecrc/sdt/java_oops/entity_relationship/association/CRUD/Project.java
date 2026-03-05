package edu.jecrc.sdt.java_oops.entity_relationship.association.CRUD;

/**
 * Represents a Project entity in the system.
 * 
 * This class is used to store and manage project-related information
 * such as project id, name, and description.
 * 
 * It follows the principle of Encapsulation by keeping
 * data members private and providing public getter/setter methods.
 * 
 * @author Anant
 * @version 1.0
 */
public class Project {

    /**
     * Unique identifier of the project.
     */
    private int id;

    /**
     * Name of the project.
     */
    private String name;

    /**
     * Brief description of the project.
     */
    private String description;

    /**
     * Default constructor.
     * Initializes a Project object without setting initial values.
     */
    public Project() {
        // Default constructor
    }

    /**
     * Parameterized constructor.
     * Initializes a Project object with specified values.
     *
     * @param id          unique project id
     * @param name        project name
     * @param description project description
     */
    public Project(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    /**
     * Returns the project id.
     *
     * @return project id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the project id.
     *
     * @param id project id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returns the project name.
     *
     * @return project name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the project name.
     *
     * @param name project name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the project description.
     *
     * @return project description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project description.
     *
     * @param description project description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Displays project details on the console.
     * This method prints all attributes of the Project object.
     */
    public void displayProjectDetails() {
        System.out.println("Project Details : ");
        System.out.println("-------------------");
        System.out.println("Id : " + getId());
        System.out.println("Name : " + getName());
        System.out.println("Description : " + getDescription());
        System.out.println();
    }
}