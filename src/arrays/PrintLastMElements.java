package arrays;

import java.util.Scanner;

public class PrintLastMElements {
	public static void main(String[] args) {
		System.out.println("Print Last M Elements !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter size of array : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter the elements : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			System.out.print("Enter number of elements you want to print : ");
			int m = sc.nextInt();

			System.out.print("Last " + m + " elements : ");
			if (m < n)
				for (int i = n - m; i < n; i++)
					System.out.print(arr[i] + " ");
			else
				System.out.println("Enter valid input !");

		}
	}
}
