package edu.jecrc.sdt.java_oops.entity_relationship.association.CRUD;

public class JavaApp {
	public static void execution() {
		Student student = new Student(1,"Ansh","ansh@gmail.com",8145556412l);
		student.displayStudentDetails();
		
		Project project = new Project(1,"Flight reservation System","It is an intelligent Ai based Reservation system");
		
		student.setProject(project);
		
		student.readProject();
		
		student.updateProject(1, "Train Reservation System", "Spring AI based Java Web App");

		student.readProject();
		
		student.deleteProjectint(1);
		
		
		
	}
}
