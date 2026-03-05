/**
 * 
 */
package edu.jecrc.sdt.java_oops.inheritance;

/**
 * 
 */
public final class SoftwareTester extends Employee {
	String designation;
	double salary;
	String role;
	double incentive;
	static String department;
	static String branch;
	static String company;
	static {
		department = "Software Testing";
		branch = "Jaipur";
		company = "Capgemini";
		city = "Jaipur";
		state = "Rajasthan";
		country = "India";
		
	}
	public void task() {
		System.out.println("Software Testing");
	}
	
	public void reverseKT() {
		System.out.println("Explation about Latest Software Testing Tools and Technologies.");
	}
	public void SoftwareTesterDetails() {
		System.out.println("Software Tester Details");
		System.out.println("----------------------------");
		System.out.println("Id : " + id);
		System.out.println("Name : " + name);
//		System.out.println("Department : " + department);
//		System.out.println("Branch : " + branch);
//		System.out.println("Company : " + company);
//		System.out.println("Name : " + name);
	}
}
