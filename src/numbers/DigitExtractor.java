package numbers;

import java.util.Scanner;

public class DigitExtractor {
	public static void main(String[] args) {
		System.out.println("Digit Extractor !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int digit, num = sc.nextInt();
			System.out.println("Digits");
			while(num != 0) {
				digit = num % 10;
				System.out.println(digit);
				num = num / 10;
			}
		}
	}
}
