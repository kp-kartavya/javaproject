package arrays;

import java.util.Scanner;

public class MinMaxInArray {
	public static void main(String[] args) {
		System.out.println("Min Max In Array !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter size of array : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter the elements : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();

			int min = arr[0], max = arr[0];
			
			System.out.print("Peak elements : ");
			for (int i = 1; i < n; i++)
				if (arr[i] > max)
					max = arr[i];
				else if (arr[i] < min)
					min = arr[i];
					
			System.out.print("Min & Max in Array : " + min + ", " + max);
		}
	}
}
