package edu.jecrc.sdt.java_oops.numbers;


public class Spy {
	public Boolean spy(int num) {
		int digitProduct = 1;
		int digitSum = 0;
		while(num != 0) {
			int digit = num % 10;
			digitProduct = digitProduct * digit;
			digitSum = digitSum + digit;
			num = num/10;
		}
		if(digitProduct == digitSum) {
			return true;
		}
		else {
			return false;
		}
	}
}
