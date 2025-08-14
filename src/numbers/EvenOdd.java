package numbers;

import java.util.Scanner;

public class EvenOdd {
	public static void main(String[] args) {
		System.out.println("Even or Odd !!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int num = sc.nextInt();
		if (num <= 0) {
			sc.close();
			throw new IllegalArgumentException("Input Valid Number");
		}
		if (num % 2 == 0)
			System.out.println("Number " + num + " is Even.");
		else
			System.out.println("Number " + num + " is Odd.");

		sc.close();

		/*	TO AVOID USING SC.CLOSE() WE CAN USE THE BELOW :
		 *	
		 *	try (Scanner sc = new Scanner(System.in);) { 
		 * 		int num = sc.nextInt();
		 * 		if (num <= 0) 
		 *			throw new IllegalArgumentException("Input Valid Number");
		 *
		 *		if (num % 2 == 0)
		 *			System.out.println("Number " + num + " is Even.");
		 *		else
		 *			System.out.println("Number " + num + " is Odd.");
		 * 	}
		 */
	}
}
