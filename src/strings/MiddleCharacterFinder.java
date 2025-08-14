package strings;

import java.util.Scanner;

public class MiddleCharacterFinder {
	public static void main(String[] args) {
		System.out.println("Middle Character Finder !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			str.toLowerCase();

			int length = str.length();

			if (length % 2 == 0)
				System.out.println(str.substring(length / 2 - 1, length / 2 + 1));
			else
				System.out.println(str.substring(length / 2, length / 2 + 1));
		}
	}
}
