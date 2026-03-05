package edu.jecrc.sdt.array;

import java.util.Scanner;

public class JavaApp {
	public static void execution() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
//		System.out.println(arr);
//		System.out.println(arr.length);
//		
		
		for(int i=0; i < size; i++) {
			System.out.println("Enter the element " + i + " : "); 
			arr[i] = sc.nextInt();
		}
		
		System.out.println();
		
		for(int i : arr) {
			System.out.println(i);
		}
	}
}