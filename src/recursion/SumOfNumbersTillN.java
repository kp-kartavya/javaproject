package recursion;

import java.util.Scanner;

public class SumOfNumbersTillN {
	public static void main(String[] args) {
		System.out.println("Sum Of Numbers Till N !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt();

			System.out.println("Sum of numbers till " + num + " is : " + sum(num));
		}
	}

	private static int sum(int num) {
		if (num <= 1)
			return 1;
		else
			return num + sum(num - 1);
	}
}
