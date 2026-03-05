package edu.jecrc.sdt.java_oops.Assignment2;

public class Reverse {
	public static int rev(int num) {
		int reverse = 0;
		int digit;
		while(num != 0) {
			digit = num%10;
			num /= 10;
			reverse = reverse*10 + digit;
		}
		return reverse;
	}
}
