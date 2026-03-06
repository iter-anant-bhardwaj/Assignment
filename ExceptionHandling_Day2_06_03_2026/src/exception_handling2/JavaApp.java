package exception_handling2;


public class JavaApp {
	public static void execution() {
		Student student = new Student(1, "Ansh", "ansh@gmail.com", 9876543210l);
		try {
			DB.verifier(null);
		}
		catch(Throwable throwable){
			throwable.printStackTrace();
			System.out.println("Student Object Not Found! Please Pass Proper Object");
		}
	}
}
