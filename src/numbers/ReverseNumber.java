package numbers;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		System.out.println("Reverse Number !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			long num = sc.nextInt(), digit, rev = 0;
			while (num != 0) {
				digit = num % 10;
				rev = (rev * 10) + digit;
				num /= 10;
			}
			System.out.println("Reversed Number : " + rev);
		}
	}
}
