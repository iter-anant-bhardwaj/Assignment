package HashSet;

import java.util.HashSet;
import java.util.Iterator;

public class JavaApp {
	public static void execution() {
		HashSet<Character> hs1 = new HashSet<Character>();
		hs1.add('w');hs1.add('*');hs1.add('I');
		
		HashSet<Character> hs2 = (HashSet<Character>) hs1.clone();
		
		System.out.println(hs1);
		System.out.println(hs2);
		System.out.println(hs1.equals(hs2));
		System.out.println(hs1.hashCode());
		System.out.println(hs2.hashCode());
		
		Iterator<Character> iterator = hs1.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		hs1.remove('w');
		System.out.println(hs1);
		System.out.println();
	}
}
