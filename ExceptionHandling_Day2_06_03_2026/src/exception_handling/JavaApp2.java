package exception_handling;

import java.util.Scanner;

public class JavaApp2 {
	public static void execution() {
		Scanner sc = new Scanner(System.in);
		try {
			
			System.out.println("Enter Id:");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter name:");
			String name = sc.nextLine();
			System.out.println("Id: " + id);
			System.out.println("name: " + name);
		}
		catch(Throwable throwable) {
			throwable.printStackTrace();
			System.out.println("Invalid Input");
		}
		finally {
			sc.close();
			System.out.println("Resource Closed");
		}
	}
}
