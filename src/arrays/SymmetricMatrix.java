package arrays;

import java.util.Scanner;

public class SymmetricMatrix {
	public static void main(String[] args) {
		System.out.println("Symmetrix Matrix - is a square matrix whose transpose is same as initial matrix !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of rows : ");
			int rows = sc.nextInt();
			System.out.print("Enter number of columns : ");
			int cols = sc.nextInt();
			int[][] arr = new int[rows][cols];
			int[][] trans = new int[cols][rows];
			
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

			for(int i = 0; i < cols; i++) {
				for(int j = 0; j < rows; j++)
					trans[i][j] = arr[j][i];
			}
			
			boolean symmetric = true;
			System.out.println("Transposed Matrix : ");
			for(int i = 0; i < cols; i++) {
				for(int j = 0; j < rows; j++) {
					System.out.print(trans[i][j] + " ");
					if(arr[i][j] != trans[i][j]) {
						symmetric = false;
						break;
					}
				}
				System.out.println();
			}
			
			System.out.println(symmetric ? "Symmetric Matrix" : "Not a Symmetric Matrix");
		}
	}
}
