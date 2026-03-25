package abstraction.main;

import java.util.function.Consumer;
import java.util.function.Predicate;

import abstraction.execution.Concrete;
import abstraction.execution.Maths;
import abstraction.execution.MyThread1;

public class JavaApp {
	public static void execution() {
//		Concrete concrete = new Concrete();
//		
//		concrete.incompleteMethod();
//		concrete.interface1.incompleteMethod();
//		
//		Maths maths = new Maths();
//		System.out.println(maths.operation.add(2, 5));
		
		
//		MyThread1 myThread1 = new MyThread1();
//		myThread1.thread.start();
		
		
		
		
//		Consumer<String> consumer = (String s) -> {
//			System.out.println("Hello " + s + "!");
//		};
//		consumer.accept("Raja");
		
		
		
//		Predicate<Integer> isEven = (Integer i) -> {
//			return ((i>0) && (i%2 == 0));
//		};
		Predicate<Integer> isEven = (Integer i) -> ((i>0) && (i%2 == 0));
		System.out.println(isEven.test(4));
		
		
		
		
		
	}
}
