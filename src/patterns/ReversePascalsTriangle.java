package patterns;

import java.util.Scanner;

public class ReversePascalsTriangle {
	public static void main(String[] args) {
		System.out.println("Reverse Pascals Triangle!!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("How many numbers ? ");
			int n = sc.nextInt();

			for (int i = 1; i <= n; i++) {
				for (int j = i; j < n; j++) {
					System.out.print(" ");
				}
				for (int k = 1; k <= i; k++) {
					System.out.print("*");
				}
				System.out.println();
			}
			for (int i = n; i >= 1; i--) {
				for (int j = i; j <= n; j++) {
					System.out.print(" ");
				}
				for (int k = 1; k < i; k++) {
					System.out.print("*");
				}
				System.out.println();
			}
		}
	}
}
