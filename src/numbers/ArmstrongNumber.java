package numbers;

import java.util.Scanner;

public class ArmstrongNumber {
	public static void main(String[] args) {
		System.out.println("Armstrong Number - a number that is equal to the sum of its own digits each raised to the power of the number of digits in the number !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt(), digit;
			int temp = num, sum = 0;
			
			while(num != 0) {
				digit = num % 10;
				sum += digit * digit * digit;
				num /= 10;
			}
			
			System.out.println(temp == sum ? temp + " is an Armstrong Number." : temp + " is not an Armstrong Number.");
		}
	}
}
