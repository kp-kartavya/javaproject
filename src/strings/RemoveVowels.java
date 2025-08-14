package strings;

import java.util.Scanner;

public class RemoveVowels {
	public static void main(String[] args) {
		System.out.println("Remove Vowels !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			str.toLowerCase();
			StringBuffer output = new StringBuffer();

			for (int i = 0; i < str.length(); i++)
				if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
						|| str.charAt(i) == 'u')
					continue;
				else
					output.append(str.charAt(i));

			System.out.println("String after removing vowels : " + output.toString());
		}
	}
}
