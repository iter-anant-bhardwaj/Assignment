/**
 * 
 */
package edu.jecrc.sdt.java_oops.assignment4;

/**
 * 
 */
public class CharacterVerifier {
	public String characterVerifier(char ch) {
		int val = (int) ch;
		if(48<=val  && val<=57) {
			return "Digit";
		}
		else if(65<=val && val<=90) {
			if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
				return "Upper Case Vowel";
			}
			else {
				return "Upper Case Consonent";
			}
		}
		else if(97<=val && val<=122) {
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				return "Lower Case Vowel";
			}
			else {
				return "Lower Case Consonent";
			}
		}
		else {
			return "Symbol";
		}
	}
}
