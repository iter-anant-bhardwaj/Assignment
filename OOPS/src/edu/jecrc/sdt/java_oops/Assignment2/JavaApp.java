package edu.jecrc.sdt.java_oops.Assignment2;

import java.util.Scanner;

public class JavaApp {
	
	public static void execution() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Number : ");
		int num = sc.nextInt();
		Disarium dm = new Disarium();
		boolean result = dm.disarium(num);
		System.out.println(result);
	}
}
