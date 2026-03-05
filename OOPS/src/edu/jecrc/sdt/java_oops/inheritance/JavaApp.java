package edu.jecrc.sdt.java_oops.inheritance;
import java.util.Scanner;

public class JavaApp {
	public static void execution() {
//		System.out.println(Child.sv);
//		Child.sm();
//		
//		Child child = new Child();
//		System.out.println(child.nsv);
//		child.nsm();
		
		
		
//		Scanner sc = new Scanner(System.in); 
//		SoftwareDeveloper sd = new SoftwareDeveloper();
//		
//		System.out.println("Enter the Id : ");
//		sd.id = sc.nextInt();
//		
//		sc.nextLine();
//		
//		System.out.println("Enter the Name : ");
//		sd.name = sc.nextLine();
//		
//		sd.SoftwareDeveloperDetails()

		
//		Student student = new Student(1,"Ansh","ansh@gmail.com",8544520112l);
////		student.id = 4; This is not possible as it is final variable
//		student.displayStudentDetails();
		
		Parent parent = new Parent();
		System.out.println(parent instanceof Parent);
		System.out.println(parent instanceof Child);
		
		Child child = new Child();
		System.out.println(child instanceof Child);
		System.out.println(child instanceof Parent);
		
	}
}
