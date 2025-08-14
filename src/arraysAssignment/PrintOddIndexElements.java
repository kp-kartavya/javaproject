package arraysAssignment;

import java.util.Scanner;

public class PrintOddIndexElements {
	public static void main(String[] args) {
		System.out.println("Print Odd Index Elements !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter size of array : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter the elements : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			System.out.println("Odd index elements : ");
			for (int i = 0; i < n; i++)
				if (i % 2 != 0)
					System.out.println("(index " + i + " : " + arr[i] + ")");

		}
	}
}
