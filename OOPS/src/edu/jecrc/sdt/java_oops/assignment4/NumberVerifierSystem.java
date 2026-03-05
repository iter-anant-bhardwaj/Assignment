/**
 * 
 */
package edu.jecrc.sdt.java_oops.assignment4;

/**
 * 
 */
public class NumberVerifierSystem {
	public String numberVerifierSystem(int num) {
		if(num == 0) {
			return "Neutral";
		}
		else if(num<0 && num%2 == 0) {
			return "Negative and Even";
		}
		else if(num<0 && num%2 != 0) {
			return "Negative and Odd";
		}
		else if(num>0 && num%2 == 0) {
			return "Positive and Even";
		}
		else {
			return "Positive and Odd";
		}
	}
}
