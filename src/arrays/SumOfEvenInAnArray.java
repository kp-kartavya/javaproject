package arrays;

import java.util.Scanner;

public class SumOfEvenInAnArray {
	public static void main(String[] args) {
		System.out.println("Sum of Even in an Array !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter number of elements : ");
			int n = sc.nextInt();
			int[] arr = new int[n];
			System.out.print("Enter values in array : ");
			for(int i = 0; i < n; i++)
				arr[i] = sc.nextInt();
			
			int sum = 0;
			System.out.print("Your Array is : ");
			for(int i = 0; i < n; i++) {
				if(arr[i] % 2 == 0)
					sum += arr[i];
			}
				
			System.out.print("Sum of Even elements in the array is : " + sum);

		}
	}
}
