package numbersAssignment;

import java.util.Scanner;

public class SumOfMultiplesOfThree {
	public static void main(String[] args) {
		System.out.println("Sum of Multiples of Three !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int digit, num = sc.nextInt();
			int sum = 0;
			while (num != 0) {
				digit = num % 10;
				if(digit % 3 == 0 )
					sum += digit;
				num = num / 10;
			}
			
			System.out.println("Sum of Multiples of Three is : " + sum);
		}
	}
}
