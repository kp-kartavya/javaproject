package strings;

import java.util.Scanner;

public class ConsecutiveCharFinder {
	public static void main(String[] args) {
		System.out.println("Consecutive Character Finder !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			str.toLowerCase();
			boolean found = false;

			for (int i = 0; i < str.length() - 1; i++) {
				if (str.charAt(i) == str.charAt(i + 1)) {
					found = true;
					break;
				}
			}
			
			System.out.println(found);
		}
	}
}
