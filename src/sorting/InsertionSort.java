package sorting;

import java.util.Scanner;

public class InsertionSort {
	public static void main(String[] args) {
		System.out.println("Insertion Sort !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			InsertionSort insertionSort = new InsertionSort();
			insertionSort.sort(arr);

			for (int i = 0; i < n; i++)
				System.out.print(arr[i] + " ");
		}
	}

	public void sort(int[] arr) {
		System.out.print("Your Sorted Array is : ");
		int n = arr.length;
		for (int i = 1; i < n; i++) {
			int j = i;

			while (j > 0 && arr[j - 1] > arr[j]) {
				int temp = arr[j];
				arr[j] = arr[j - 1];
				arr[j - 1] = temp;
				
				j -= 1;
			}
		}
	}
}
