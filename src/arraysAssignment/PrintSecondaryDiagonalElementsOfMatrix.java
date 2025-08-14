package arraysAssignment;

import java.util.Scanner;

public class PrintSecondaryDiagonalElementsOfMatrix {
	public static void main(String[] args) {
		System.out.println("Print Secondary Diagonal Elements of Matrix !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of rows : ");
			int rows = sc.nextInt();
			System.out.print("Enter number of columns : ");
			int cols = sc.nextInt();

			if (rows == cols) {
				int[][] arr = new int[rows][cols];

				System.out.print("Enter the maxtrix : ");
				for (int i = 0; i < rows; i++)
					for (int j = 0; j < cols; j++)
						arr[i][j] = sc.nextInt();

				for (int i = 0; i < rows; i++) {
					for (int j = 0; j < cols; j++)
						System.out.print(arr[i][j] + " ");
					System.out.println();
				}
				System.out.println("Diagonal elements are : ");
				for (int i = 0; i < rows; i++) {
					for (int j = 0; j < cols; j++)
						if (i + j == cols - 1)
							System.out.print(arr[i][j] + " ");
				}
			} else
				System.out.println("Rows must be equal to Columns !");
		}
	}
}
