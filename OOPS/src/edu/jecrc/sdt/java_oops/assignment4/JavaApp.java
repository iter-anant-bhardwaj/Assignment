/**
 * 
 */
package edu.jecrc.sdt.java_oops.assignment4;

import java.util.Scanner;

/**
 * 
 */
public class JavaApp {
	public static void execution() {
		Scanner sc = new Scanner(System.in);
//		int num;
//		System.out.println("Enter the number : ");
//		num = sc.nextInt();
//		NumberVerifierSystem nvs = new NumberVerifierSystem();
//		String ans = nvs.numberVerifierSystem(num);
//		System.out.println(ans);
		
		char ch;
		System.out.println("Enter character : ");
		ch = sc.next().charAt(0);
		CharacterVerifier chv = new CharacterVerifier();
		String ans = chv.characterVerifier(ch);
		System.out.println(ans);
	}
}
