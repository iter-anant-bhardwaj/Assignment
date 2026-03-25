package abstraction.execution;

public class Maths{
	public Operation operation = (a, b) -> {
		return ("The sum of " + a + " and " + b + " is " + (a+b));
	};
}
