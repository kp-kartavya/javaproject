package numbersAssignment;

import java.util.Scanner;

public class OccurenceCounter {
	public static void main(String[] args) {
		System.out.println("Occurence Counter !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int digit, num = sc.nextInt();
			System.out.println("Enter the Digit whose occurence you want to check : ");
			int occur = sc.nextInt(), count = 0;
			while (num != 0) {
				digit = num % 10;
				if (digit == occur)
					count++;
				num = num / 10;

			}

			System.out.println("Count of Digits is : " + count);
		}
	}
}
