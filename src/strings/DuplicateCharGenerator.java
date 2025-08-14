package strings;

import java.util.Scanner;

public class DuplicateCharGenerator {
	public static void main(String[] args) {
		System.out.println("Duplicate Char Generator !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			StringBuffer output = new StringBuffer();

			for (int i = 0; i < str.length(); i++) {
				output.append(str.charAt(i));
				output.append(str.charAt(i));
			}

			System.out.println(output.toString());
		}
	}
}
