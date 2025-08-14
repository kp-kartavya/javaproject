package strings;

import java.util.Scanner;

public class ReplaceWithNextChar {
	public static void main(String[] args) {
		System.out.println("Replace With Next Character !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			str.toLowerCase();
			String output = " ";
			for (int i = 0; i < str.length(); i++)
				output = output + (char)(str.charAt(i) + 1);
			
			
			System.out.println("Output String : " + output);
		}
	}
}
