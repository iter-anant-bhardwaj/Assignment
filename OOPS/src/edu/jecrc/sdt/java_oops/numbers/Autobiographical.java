/**
 * 
 */
package edu.jecrc.sdt.java_oops.numbers;
/**
 * 
 */
public class Autobiographical {
	public Boolean autobiographical(int num) {

		int digitCount = 0;
		int digitSum = 0;
		while(num != 0) {
			int digit = num % 10;
			digitCount++;
			digitSum = digitSum + digit;
			num = num/10;
		}
		if(digitCount == digitSum) {
			return true;
		}
		else {
			return false;
		}
		
	}
}
