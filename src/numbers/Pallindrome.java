package numbers;

import java.util.Scanner;

public class Pallindrome {
	public static void main(String[] args) {
		System.out.println("Pallindrome !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter Number : ");
			long num = sc.nextInt(), digit, rev = 0;
			long temp = num;
			while (temp != 0) {
				digit = temp % 10;
				rev = (rev * 10) + digit;
				temp /= 10;
			}
			if (rev == num)
				System.out.println("Number is Pallindrome");
			else
				System.out.println("Number is not a Pallindrome");
			
			/* OR YOU CAN TRY BELOW APPROACH
			 * System.out.print("Enter Number : ");
			 * String num = sc.next();
			 * StringBuffer sb =  new StringBuffer(num);
			 * String rev = sb.reverse().toString();
			 * 
			 * System.out.print(num.equals(rev) ? "Number is Pallindrome" : "Number is not a Pallindrome");
			 * 
			 */
		}
	}
}
