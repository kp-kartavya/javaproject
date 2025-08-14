package numbers;

import java.util.Scanner;

public class Fibonacci {
	public static void main(String[] args) {
		System.out.println("Fibonacci !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Range : ");
			int num = sc.nextInt();
			
			/* WITHOUT RECURSION
			 * 
			 * int first = 0, second = 1, third = 0;
			 * System.out.print(first + " " + second + " ");
			 * for(int i = 3; i <= num; i++) {
			 *		third = first + second;
			 *		System.out.print(third + " ");
			 *		first = second;
			 *		second = third;
			 * }
			 */

			/* USING RECURSION */
			for(int i = 0; i < num; i++) {
				System.out.print(fibonacciSeries(i) + " ");
			}
			
		}
	}
	
	private static int fibonacciSeries(int range) {
		if(range == 0 || range == 1) {
			return range;
		}
		return fibonacciSeries(range - 1) + fibonacciSeries(range - 2);
	}
}
