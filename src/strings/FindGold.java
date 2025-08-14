package strings;

import java.util.Scanner;

public class FindGold {
	public static void main(String[] args) {
		System.out.println("Find Gold !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine(), gold = "gold";
			str.toLowerCase();
			boolean found = false;
			for(int i = 0; i < str.length(); i++) {
				int k = i, j;
				for(j = 0; j < gold.length(); j++) {
					if(str.charAt(k) != gold.charAt(j)) {
						break;
					}
					k++;
				}
				if(j == gold.length()) {
					found = true;
					break;
				}
			}
			
			System.out.println(found ? "Found Gold." : "Gold not found.");
		}
	}
}
