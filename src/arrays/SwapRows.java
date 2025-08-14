package arrays;

import java.util.Scanner;

public class SwapRows {
	public static void main(String[] args) {
		System.out.println("Swap Rows !!!");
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

			System.out.print("Enter Rows to Swap : ");
			System.out.println("Row 1 : ");
			int row1 = sc.nextInt();
			System.out.println("Row 2 : ");
			int row2 = sc.nextInt();
			int temp = 0;

			for (int i = 0; i < cols; i++) {
				temp = arr[row1 - 1][i];
				arr[row1 - 1][i] = arr[row2 - 1][i];
				arr[row2 - 1][i] = temp;
			}
			
			System.out.println("Your matrix after swapping rows " + row1 + " & " + row2 + " is : ");
			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < cols; j++)
					System.out.print(arr[i][j] + " ");
				System.out.println();
			}

		}
	}
}
