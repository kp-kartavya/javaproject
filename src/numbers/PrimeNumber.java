package numbers;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		System.out.println("Prime Number !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter From : ");
			int start = sc.nextInt();
			System.out.print("Enter To : ");
			int end = sc.nextInt();

			for (int i = start; i <= end; i++) {
				int count = 0;
				if(i > 1) {
					for (int j = 2; j < i/2; j++) {
						if (i % j == 0) {
							count++;
							break;
						}
					}
					if (count == 0)
						System.out.print(i + " ");
				}
			}
		}
	}
}
