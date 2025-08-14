package numbers;

import java.util.Scanner;

public class SpecialTwoDigitNumber {
	public static void main(String[] args) {
		System.out.println(
				"Special Two Digit Number - if the sum of both the digits plus the product of both the digits is equal to the number itself !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int digit1, digit2, sum = 0, num = sc.nextInt();
			digit1 = num % 10;
			digit2 = num / 10;
			sum = (digit1 + digit2) + (digit1 * digit2);
			System.out.println(sum == num ? num + "is a Special Number" : num + "is Not a Special Number");
		}
	}
}
