package strings;

import java.util.Scanner;

public class MaxOccurenceFinder {
	public static void main(String[] args) {
		System.out.println("Max Occurence Finder !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			int[] arr = new int[256];

			for (int i = 0; i < str.length(); i++) {
				arr[(int)str.charAt(i)]++;
			}
			
			int m = 0;
			
			for(int i = 0; i < arr.length; i++)
				if(arr[i] > arr[m])
					m = i;
			
			System.out.println("Max occurences : " + (char) m);
			
		}
	}
}
