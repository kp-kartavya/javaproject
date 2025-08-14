package numbers;

import java.util.Scanner;

public class IntegerToBinary {
	public static void main(String[] args) {
		System.out.println("Integer to Binary !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			int num = sc.nextInt();
			int[] binary = new int[10];
			int i = 0;
			
			while(num != 0) {
				binary[i] = num % 2;
				num /= 2;
				i++;
			}
			
			System.out.print("Binary : ");
			for(int j = i-1; j>=0; j--) {
				System.out.print(binary[j]);
			}
			
			/* USING INBUILT FUNCTIONS
			* System.out.print("Enter Number : ");
			* int num = sc.nextInt();
			* System.out.printLN("Binary : " + Integer.toBinaryString(num));
			*/
		}
	}
}
