package recursion;

import java.util.Scanner;

public class CalculateThePower {
	public static void main(String[] args) {
		System.out.println("Calculate the Power !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt();
			System.out.print("Enter Power : ");
			int exponent = sc.nextInt();
			System.out.println(exponent + " powers " + num + " is : " + power(num, exponent));
		}
	}

	private static int power(int base, int exponent) {
		if (exponent == 1)
			return base;
		else if (exponent == 0)
			return 1;
		else
			return base * power(base, exponent - 1);
	}
}
