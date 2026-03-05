package exceptionHandling;



public class JavaApp2 {
	public static void execute() {
		int i = 10;
		int j = 0;
		String s = null;
		
		try {
			System.out.println(s + " " + s.length());
			
		}
		catch(NullPointerException ae){
			System.out.println("Cannot perform this.");
		}
	}
}
