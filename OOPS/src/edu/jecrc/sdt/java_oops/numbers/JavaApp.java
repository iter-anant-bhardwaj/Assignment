package edu.jecrc.sdt.java_oops.numbers;
import java.util.Scanner;

public class JavaApp {
	public static void javaApp() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
        int num = sc.nextInt();
        
        Autobiographical auto = new Autobiographical();
		Boolean result = auto.autobiographical(num);
		System.out.println(result);
		
//		Spy s = new Spy();
//		Boolean resultS = s.spy(num);
//		System.out.println(resultS);
		sc.close();
	}
}
