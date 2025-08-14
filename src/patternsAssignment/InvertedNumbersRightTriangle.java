package patternsAssignment;

import java.util.Scanner;

public class InvertedNumbersRightTriangle {
	public static void main(String[] args) {
		System.out.println("Inverted Numbers Right Triangle!!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("How many numbers ? ");
			int n = sc.nextInt();
			System.out.print("Which number you want to print ? ");
			int num = sc.nextInt();
			for(int i = n; i >= 1; i--) {
				for(int j = 1; j <= i; j++)
					System.out.print(num + " ");
				System.out.println();
			}
		}
	}
}
