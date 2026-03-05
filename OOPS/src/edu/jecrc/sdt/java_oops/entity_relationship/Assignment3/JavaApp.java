/**
 * 
 */
package edu.jecrc.sdt.java_oops.entity_relationship.Assignment3;

/**
 * 
 */
public class JavaApp {
	public static void execution() {
		University university = new University(1,"RTU","Kota");
		university.displayUniversityDetails();
		
		College college = new College(1,"JECRC","Jaipur");
//		college.displayCollegeDetails();
		
		Department department = new Department();
//		department.displayDepartmentDetails();
		
		Student student =new Student(1,"Ansh","ansh@gmail.com",7894845220l);
		student.displayStudentDetails();
		
		Project project = new Project(1,"Flight reservation System","It is an intelligent Ai based Reservation system");
//		project.displayProjectDetails();
		
		university.setCollege(college);
		university.readCollege();
		
		college.setDepartment(department);
		college.readDepartment();
		
		department.setStudent(student);
		department.readStudent();
		
		student.setProject(project);
		student.readProject();
		
	}
}
