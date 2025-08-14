package numbersAssignment;

import java.util.Scanner;

public class AllSpecialTwoDigitNumber {
	public static void main(String[] args) {
		System.out.println(
				"Special Two Digit Number - if the sum of both the digits plus the product of both the digits is equal to the number itself !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter1 From : ");
			int num1 = sc.nextInt();
			System.out.print("Enter To : ");
			int num2 = sc.nextInt();
			int digit1, digit2, sum = 0;
			for (int i = num1; i <= num2; i++) {
				digit1 = i % 10;
				digit2 = i / 10;
				sum = (digit1 + digit2) + (digit1 * digit2);
				if (sum == i)
					System.out.println(i);
			}
		}
	}
}
