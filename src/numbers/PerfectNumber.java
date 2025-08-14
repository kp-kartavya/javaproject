package numbers;

import java.util.Scanner;

public class PerfectNumber {
	public static void main(String[] args) {
		System.out.println("Perfect Number - a positive integer that equals the sum of its proper divisors (divisors excluding the number itself) !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt();
			
			System.out.println(isPerfect(num) ? num + " is Perfect Number" : num + " is not a Perfect Number.");
			
		}
	}
	
	private static boolean isPerfect(int num) {
		int sum = 0;
		for(int i = 1; i < num; i++) {
			if(num % i == 0)
				sum += i;
		}
		
		return sum == num;
	}
}
