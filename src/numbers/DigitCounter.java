package numbers;

import java.util.Scanner;

public class DigitCounter {
	public static void main(String[] args) {
		System.out.println("DigitCounter !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt();
			int count = 0;
			while (num != 0) {
				num = num / 10;
				count++;
			}

			System.out.println("Count of Digits is : " + count);
		}
	}
}
