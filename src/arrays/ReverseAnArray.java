package arrays;

import java.util.Scanner;

public class ReverseAnArray {
	public static void main(String[] args) {
		System.out.println("Revese an Array !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter size of array : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter the elements : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			System.out.print("Peak elements : ");
			for (int i = 1; i < n; i++)
				if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1])
					System.out.print(arr[i] + " ");
		}
	}
}
