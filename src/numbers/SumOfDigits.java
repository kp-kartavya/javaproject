package numbers;

import java.util.Scanner;

public class SumOfDigits {
	public static void main(String[] args) {
		System.out.println("Sum of Digits !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int digit, sum = 0, num = sc.nextInt();
			while (num != 0) {
				digit = num % 10;
				sum = sum + digit;
				num = num / 10;
			}
			System.out.println("Sum of Digits is " + sum);
		}
	}
}
