package numbersAssignment;

import java.util.Scanner;

public class SumOfEvenOddDigits {
	public static void main(String[] args) {
		System.out.println("Sum of Even Odd Digits !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int digit, num = sc.nextInt();
			int even = 0, odd = 0;
			if(num <= 0)
				throw new IllegalArgumentException("Invalid Number");
			while (num != 0) {
				digit = num % 10;
				if(digit % 2 == 0)
					even += digit;
				else
					odd += digit;
				num = num / 10;
			}
			
			System.out.println("Even Sum : " + even);
			System.out.println("Odd Sum : " + odd);
		}
	}
}
