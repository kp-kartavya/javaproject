package numbers;

import java.util.Scanner;

public class SumOfPrimeDigits {
	public static void main(String[] args) {
		System.out.println("Sum of Prime Digits!!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int digit, num = sc.nextInt();
			int sum = 0;
			while (num != 0) {
				digit = num % 10;
				if(digit == 2 || digit == 3 || digit == 5 || digit == 7 )
					sum += digit;
				num = num / 10;
			}
			
			System.out.println("Sum of Prime is : " + sum);
		}
	}
}
