package recursion;

import java.util.Scanner;

public class SumOfCubes {
	public static void main(String[] args) {
		System.out.println("Sum of Cubes !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			double num = sc.nextDouble();
			
			System.out.println("Sum of Cubes till " + num + " is : " + sumOfCubes(num));
		
		}
	}

	private static double sumOfCubes(double base) {
		if (base == 0)
			return 0;
		else
			return Math.pow(base, 3) + sumOfCubes(base - 1);
	}

}
