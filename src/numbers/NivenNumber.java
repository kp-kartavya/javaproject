package numbers;

import java.util.Scanner;

public class NivenNumber {
	public static void main(String[] args) {
		System.out.println("Niven Number aka Harshad number, is a number that is divisible by the sum of its digits !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt();

			System.out.println(num % sum(num) == 0 ? num + " is a Niven Number" : num + " is not a Niven Number");
		}
	}

	private static int sum(int num) {
		int digit, sum = 0;
		while (num != 0) {
			digit = num % 10;
			sum = sum + digit;
			num = num / 10;
		}

		return sum;
	}
}
