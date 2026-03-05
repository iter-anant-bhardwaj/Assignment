package edu.jecrc.sdt.java_oops.Assignment2;

public class Disarium {
	public static boolean disarium(int num) {
		int result = 0;
		int count = 0;
		int rev = Reverse.rev(num);
		while(rev != 0) {
			count++;
			int digit = rev % 10;
			rev = rev / 10;
			result = result + (int)Math.pow(digit, count);
		}
		if(result == num) {
			return true;
		}
		else {
			return false;
		}
	}
}
