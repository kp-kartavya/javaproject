package arrays;

import java.util.Scanner;

public class SparseMatrix {
	public static void main(String[] args) {
		System.out.println("Sparse Matrix - is a matrix in which (rows * cols) / 2 of the elements are zero. !!!");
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

			int count = 0;
			System.out.println("Your matrix is : ");
			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < cols; j++) {
					if (arr[i][j] == 0)
						count++;					
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}

			System.out.println(count > (rows * cols) / 2 ? "Sparse Matrix " : "Not Sparse Matrix");
		}
	}
}
