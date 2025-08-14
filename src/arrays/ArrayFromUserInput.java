package arrays;

import java.util.Scanner;

public class ArrayFromUserInput {
	public static void main(String[] args) {
		System.out.println("Array From User Input !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			for(int i = 0; i < n; i++)
				arr[i] = sc.nextInt();
			
			System.out.print("Your Array is : ");
			for(int i = 0; i < n; i++)
				System.out.print(arr[i] + " ");
		}
	}
}
