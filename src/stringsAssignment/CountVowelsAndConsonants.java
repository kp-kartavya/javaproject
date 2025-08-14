package stringsAssignment;

import java.util.Scanner;

public class CountVowelsAndConsonants {
	public static void main(String[] args) {
		System.out.println("Count Vowels And Consonants !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			str.toLowerCase();
			int vowels = 0, consonants = 0;
			
			for (int i = 0; i < str.length(); i++)
				if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
						|| str.charAt(i) == 'u')
					vowels++;
				else
					consonants++;

			System.out.println("Number of vowels : " + vowels);
			System.out.println("Number of consonants : " + consonants);
		}
	}
}
