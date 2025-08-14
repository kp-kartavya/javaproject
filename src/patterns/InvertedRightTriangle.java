package patterns;

import java.util.Scanner;

public class InvertedRightTriangle {
	public static void main(String[] args) {
		System.out.println("Inverted Right Triangle!!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("How many numbers ? ");
			int n = sc.nextInt();
			
			for(int i = n; i >= 1; i--) {
				for(int j = 1; j <= i; j++)
					System.out.print(j + " ");
				System.out.println();
			}
		}
	}
}
