package abstraction.execution;

public class MyThread1 {
	public Runnable runnable = () -> {
		System.out.println("Thread Created");
	};
	public Thread thread = new Thread(runnable);
}
