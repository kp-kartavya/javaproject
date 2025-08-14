package searching;

import java.util.Scanner;

public class LinearSearch {
	public static void main(String[] args) {
		System.out.println("Linear Search !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			System.out.print("Enter number you want to search : ");
			int num = sc.nextInt();

			System.out.println("Element found at index : " + linearSearch(arr, num));
		}
	}

	public static int linearSearch(int[] arr, int num) {
		int n = arr.length;
		for (int i = 1; i < n - 1; i++) {
			if(num == arr[i] )
				return i;
		}
		return -1;
	}
}
