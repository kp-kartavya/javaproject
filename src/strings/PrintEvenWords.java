package strings;

import java.util.Scanner;

public class PrintEvenWords {
	public static void main(String[] args) {
		System.out.println("Duplicate Char Generator !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			String [] words = str.split(" ");
			
			for(int i = 0; i < words.length; i++) {
				if(words[i].length() % 2 == 0) 
					System.out.print(words[i] + " ");
			}
			
			/* USING TOKENIZER
			 * StringTokenizer tokenizer = new StringTokenizer(str);
			 * 
			 * while(tokenizer.hasMoreTokens()) { 
			 * 		String eachToken = tokenizer.nextToken();
			 * 		if(eachToken.length() % 2 == 0) 
			 * 			System.out.print(eachToken + " "); 
			 * }
			 * 
			 */
		}
	}
}
