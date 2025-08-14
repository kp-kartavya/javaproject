package patterns;

import java.util.Scanner;

public class PascalsTriangle {
	public static void main(String[] args) {
		System.out.println("Pascals Triangle!!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("How many numbers ? ");
			int n = sc.nextInt();

			for (int i = 0; i <= n - 1; i++) {
				for (int j = 0; j <= i; j++)
					System.out.print("* ");
				System.out.println();
			}
			for (int i = n - 1; i >= 0; i--) {
				for (int j = 0; j <= i - 1; j++)
					System.out.print("* ");
				System.out.println();
			}
		}
	}
}
