package exception_handling2;

public class StudentNotFoundException extends RuntimeException {
	@Override
	public String getMessage() {
		return "Student Object Does Not Exist";
	}
}
