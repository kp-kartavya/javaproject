package stringsAssignment;

import java.util.Scanner;

public class EndWith {
	public static void main(String[] args) {
		System.out.println("End Checker !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter First String : ");
			String str1 = sc.nextLine();
			System.out.print("Enter Second String : ");
			String str2 = sc.nextLine();

			System.out.println(str1.endsWith(str2) ? str1 + " contains " + str2 : str1 + " does not contain " + str2);
		}
	}
}
