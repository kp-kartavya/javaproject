package stringsAssignment;

import java.util.Scanner;

public class PallindromeString {
	public static void main(String[] args) {
		System.out.println("Reverse a String !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String input = sc.next(), output = "";
			for (int i = input.length() - 1; i >= 0; i--) {
				output += input.charAt(i);
			}

			System.out.println(input.equalsIgnoreCase(output) ? input + " is a Pallindrome." : input + " is not a Pallindrome.");
		}
	}
}
