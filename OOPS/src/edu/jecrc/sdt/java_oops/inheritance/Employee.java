package edu.jecrc.sdt.java_oops.inheritance;

public sealed class Employee permits SoftwareDeveloper, SoftwareTester {
	int id;
	String name;
	String mailid;
	long contactNumber;
	static String city;
	static String state;
	static String country;
	public void entry() {
		System.out.println("Employee enter into the campus.");
	}
	public void login() {
		System.out.println("Employee logged into the office.");
	}
	public void logout() {
		System.out.println("Employee logged out from the office.");
	}
	public void exit() {
		System.out.println("Employee exits from the campus.");
	}
}
