package patterns;

import java.util.Scanner;

public class InvertedMirroredRightTriangle {
	public static void main(String[] args) {
		System.out.println("Inverted Mirrored Right Triangle!!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("How many numbers ? ");
			int n = sc.nextInt();

			for(int i = n; i >= 1; i--) {
				for (int j = 1; j <= n; j++) {
					if (j <= n - i)
						System.out.print(" ");
					else
						System.out.print(j);
				}
				System.out.println();
			}
		}
	}
}
