package numbers;

import java.util.Scanner;

public class LeapYear {
	public static void main(String[] args) {
		System.out.println("Leap Year !!!");
		try (Scanner sc = new Scanner(System.in);) {
			int year = sc.nextInt();
			if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
				System.out.println("Year " + year + " is Leap Year");
			else
				System.out.println("Year " + year + " is not a Leap Year");
		}

	}
}
