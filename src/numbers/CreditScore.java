package numbers;

import java.util.Scanner;

public class CreditScore {
	public static void main(String[] args) {
		System.out.println("Credit Score !!!");
		try (Scanner sc = new Scanner(System.in);) {
			System.out.print("Enter your credit score : ");
			int creditScore = sc.nextInt();
			if(creditScore < 400 || creditScore > 850)
				System.out.println("Invalid Credit Score");
			if(creditScore >= 400 && creditScore <600)
				System.out.println("Silver Card");
			else if(creditScore >= 600 && creditScore < 800)
				System.out.println("Gold Card");
			else
				System.out.println("Platinum Card");
		}
	}
}
