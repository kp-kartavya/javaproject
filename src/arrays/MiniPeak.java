package arrays;

import java.util.Scanner;

public class MiniPeak {
	public static void main(String[] args) {
		System.out.println("Mini Peaks - elements greater than value on left and right !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter size of array : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
		
			System.out.print("Enter the elements : ");
			for (int i = 0; i < n; i++)
				arr[i] = sc.nextInt();
			
			
		}
	}
}
