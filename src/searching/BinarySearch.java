package searching;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
	public static void main(String[] args) {
		System.out.println("Binary Search !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			Arrays.sort(arr);
			System.out.print("Enter number you want to search : ");
			int num = sc.nextInt();
			int index = binarySearch(arr, num, 0, n - 1);
			System.out.println(index == -1 ? "ELement not found" : "Element found at index : " + index);
		}
	}

	public static int binarySearch(int[] arr, int num, int first, int last) {
		while (first <= last) {
			int mid = (first + last) / 2;

			if (arr[mid] == num)
				return mid;

			if (arr[mid] < num)
				first = mid + 1;

			if (arr[mid] > num)
				last = mid - 1;
		}
		return -1;
	}
}
