package arrays;

import java.util.Scanner;

public class SwapColumns {
	public static void main(String[] args) {
		System.out.println("Transpose Matrix !!!");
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

			System.out.println("Enter columns to Swap : ");
			System.out.println("Column 1 : ");
			int col1 = sc.nextInt();
			System.out.println("Column 2 : ");
			int col2 = sc.nextInt();
			int temp = 0;

			for (int i = 0; i < cols; i++) {
				temp = arr[col1 - 1][i];
				arr[col1 - 1][i] = arr[col2 - 1][i];
				arr[col2 - 1][i] = temp;
			}
			
			System.out.println("Your matrix after swapping columns " + col1 + " & " + col2 + " is : ");
			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < cols; j++)
					System.out.print(arr[i][j] + " ");
				System.out.println();
			}

		}
	}
}
