package strings;

import java.util.Scanner;

public class StringReverse {
	public static void main(String[] args) {
		System.out.println("Reverse a String !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String input = sc.next(), output = "";
			for (int i = input.length() - 1; i >= 0; i--) {
				output += input.charAt(i);
			}

			System.out.println(input + " : " + output);

			/*
			 * USING STRING BUFFER CLASS
			 * 
			 * System.out.println(input + " : " + new StringBuffer(output).reverse());
			 * 
			 */
		}
	}
}
