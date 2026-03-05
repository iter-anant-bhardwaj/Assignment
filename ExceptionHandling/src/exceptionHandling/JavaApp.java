package exceptionHandling;



public class JavaApp {
	public static void execute() {
		int i = 10;
		int j = 0;
		
		try {
			int k = i/j;
			System.out.println(k);
			
		}
		catch(ArithmeticException ae){
			System.out.println(ae);
			System.out.println("Cannot divide any number by zero");
		}
	}
}
