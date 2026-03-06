package exception_handling;

import java.util.ArrayList;

public class JavaApp {
	public static void execution() {
		try {
			ArrayList<Integer> a1 = new ArrayList<Integer>();
			for(int i=1;i<=5;i++) {
				a1.add(i);
			}
			
			for(int i=0;i<=a1.size();i++) {
				System.out.println(a1.get(i));
			}
			
				
			int arr[] = new int[5];
			int data = 1;
			for(int i=0;i<arr.length;i++) {
				arr[i] = data;
				data++;
			}
			for(int i=0;i<=5;i++) {
				System.out.println(arr[i]);
			}
			
			String st = "java";
			for(int i=0;i<st.length();i++) {
				System.out.println(st.charAt(i));
			}
		}
		catch(Throwable throwable) {
//			System.out.println(throwable.toString());
//			System.out.println(throwable.getMessage());
			throwable.printStackTrace();
			System.out.println("Exception Handled");
		}
	}
}
