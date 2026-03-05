package collection_frmaework_list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class JavaApp {
	public static void execution() {
//		ArrayList<Integer> al1 = new ArrayList<Integer>();
//		al1.add(1); al1.add(-2); al1.add(3);
//		al1.add(-4); al1.add(5); al1.add(-6);
//		
//		System.out.println(al1);
//		
//		ArrayList<Integer> al2 = (ArrayList<Integer>) al1.clone();
//		System.out.println(al2);
//		
//		System.out.println(al1.equals(al2));
//		
//		System.out.println(al1.hashCode());
//		System.out.println(al2.hashCode());
		
		
		
		
		
		
		
//		ArrayList al1 = new ArrayList();
//		al1.add(1); al1.add(1); al1.add(1); al1.add(true); al1.add(12.34);
//		al1.add("Java"); al1.add('j'); al1.add(null); al1.add(null); al1.add(new Product(1, "Apsra", "Pencil", 12.34));  //we can also store object use toString() if value is needed
//		
//		System.out.println(al1);
		
		
		
		
		
		
		
		ArrayList<Integer> al1 = new ArrayList<Integer>();
		al1.add(1); al1.add(2); al1.add(3);
		al1.add(4); al1.add(5); 
		
		al1.add(2,33);
		al1.addFirst(111);
		al1.addLast(333);
		
		
		System.out.println("Forward");
		Iterator<Integer> iterator = al1.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
		System.out.println("Bakward");
		ListIterator<Integer> data = al1.listIterator(5);
		while(data.hasPrevious()) {
			System.out.println(data.previous());
		}
		
//		System.out.println(al1);
		
		
		
	}
	
}
