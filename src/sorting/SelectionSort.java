package sorting;

import java.util.Scanner;

public class SelectionSort {
	public static void main(String[] args) {
		System.out.println("Selection Sort !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			SelectionSort selectionSort = new SelectionSort();
			selectionSort.sort(arr);

			for (int i = 0; i < n; i++)
				System.out.print(arr[i] + " ");
		}
	}

	public void sort(int[] arr) {
		System.out.print("Your Sorted Array is : ");
		int n = arr.length, min, temp;
		for (int i = 1; i < n - 1; i++) {
			min = i;

			for (int j = i + 1; j < n; j++)
				if (arr[j] < arr[min]) {
					min = j;
				}
			temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}
	}
}
