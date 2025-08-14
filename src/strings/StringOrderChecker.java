package strings;

import java.util.Arrays;
import java.util.Scanner;

public class StringOrderChecker {
	public static void main(String[] args) {
		System.out.println("String Order Checker !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter String : ");
			String str = sc.nextLine();
			str.toLowerCase();
			
			char[] arr = str.toCharArray();
			Arrays.sort(arr);
			System.out.println(new String(arr).equals(str));
		}
	}
}
