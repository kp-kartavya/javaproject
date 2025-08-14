package sorting;

import java.util.Scanner;

public class BubbleSort {
	public static void main(String[] args) {
		System.out.println("Bubble Sort !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			BubbleSort bubbleSort = new BubbleSort();
			bubbleSort.enhancedSort(arr);

			for (int i = 0; i < n; i++)
				System.out.print(arr[i] + " ");
		}
	}

	public void sort(int[] arr) {
		System.out.print("Your Sorted Array is : ");
		int n = arr.length;
		for (int i = 1; i < n; i++) {
			for (int j = 0; j < n - i; j++)
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
		}
	}

	public void enhancedSort(int[] arr) {
		System.out.print("Your Sorted Array is : ");
		int i = 0, n = arr.length;
		boolean swap = true;

		while (swap) {
			swap = false;
			i++;
			for (int j = 0; j < n - i; j++)
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swap = true;
				}
		}
	}
}
