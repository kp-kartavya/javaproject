package arrays;

import java.util.Scanner;

public class PrintMatrix {
	public static void main(String[] args) {
		System.out.println("Print Matrix !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of rows : ");
			int rows = sc.nextInt();
			System.out.print("Enter number of columns : ");
			int cols = sc.nextInt();
			int[][] arr = new int[rows][cols];

			System.out.print("Enter the maxtrix : ");

			for (int i = 0; i < rows; i++)
				for (int j = 0; j < cols; j++)
					arr[i][j] = sc.nextInt();

			System.out.println("Your matrix is : ");
			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < cols; j++)
					System.out.print(arr[i][j] + " ");
				System.out.println();
			}
		}
	}
}
