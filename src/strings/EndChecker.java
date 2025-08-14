package strings;

import java.util.Scanner;

public class EndChecker {
	public static void main(String[] args) {
		System.out.println("End Checker !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter First String : ");
			String str1 = sc.nextLine();
			System.out.print("Enter Second String : ");
			String str2 = sc.nextLine();

			int count = 0;

			for (int i = str1.length() - 1, j = str2.length() - 1; j >= 0; i--, j--)
				if (str1.charAt(i) == str2.charAt(j))
					count++;

			System.out.println(count == str2.length() ? str1 + " contains " + str2 : str1 + " does not contain " + str2);
		}
	}
}
