package Task2;

public class JavaApp {
	public static void execution() {
		Employee dev = new Developer("Arjun", 201);
        Employee tester = new Tester("Meena", 202);

        dev.work();
        tester.work();
	}
}
