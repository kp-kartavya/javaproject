package recursion;

import java.util.Scanner;

public class Factorial {
	public static void main(String[] args) {
		System.out.println("Factorial !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt();
			int fact = factorial(num);

			System.out.println("Factorial of " + num + " is : " + fact);
		}
	}

	private static int factorial(int num) {
		if (num == 0 || num == 1)
			return 1;
		else
			return num * factorial(num - 1);
	}
}
