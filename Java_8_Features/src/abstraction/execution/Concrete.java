package abstraction.execution;

public class Concrete implements Interface{
	@Override
	public void incompleteMethod() {
		System.out.println("This is an incomplete method");
	}
	
	public Interface interface1 = () -> {
		System.out.println("incomplete Method of class concrete");
	};
}
