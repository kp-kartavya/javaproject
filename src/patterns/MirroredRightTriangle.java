package patterns;

import java.util.Scanner;

public class MirroredRightTriangle {
	public static void main(String[] args) {
		System.out.println("Mirrored Right Triangle!!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("How many numbers ? ");
			int n = sc.nextInt();

			for (int i = 1; i <= n; i++) {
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
