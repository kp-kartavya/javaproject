package strings;

import java.util.Scanner;

public class WordCounter {
	public static void main(String[] args) {
		System.out.println("Word Counter !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			int count = 0;
			for(int i = 0 ; i< str.length(); i++)
				if(Character.isWhitespace(str.charAt(i)))
					count++;
			
			System.out.println("Number of occurences : " + count);
			
			/* TO COUNT WHITESPACES YOU CAN USE SPLIT
			 *  System.out.println("Number of occurences : " + str.split(" ").length);
			 */
		}
	}
}
