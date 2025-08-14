package arrays;

import java.util.Scanner;

public class SumOfPositiveNegative {
	public static void main(String[] args) {
		System.out.println("Sum Of Positive Negative !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			int psum = 0, nsum = 0;
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			System.out.print("Your Array is : ");
			for (int i = 0; i < n; i++) {
				if (arr[i] < 0 && arr[i] != 0)
					nsum += arr[i];
				else if (arr[i] > 0 && arr[i] != 0)
					psum += arr[i];

			}

			System.out.print("Sum of positive & negative are : " + psum + " " + nsum + " respectively.");

		}
	}
}
