package numbers;

import java.util.Scanner;

public class DuckNumber {
	public static void main(String[] args) {
		System.out.println("Duck Number !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter Number : ");
			int num = sc.nextInt();
			boolean isDuck = false;
			while(num != 0) {
				int digit = num % 10;
				if(digit == 0) {
					isDuck = true;
					break;
				}
				num = num / 10;
			}
			if(isDuck == true)
				System.out.println("The number you have entered is a Duck number !!");
			else
				System.out.println("The number you have entered is not a Duck number !!");
		}
	}
}
