package stackProblems;

import stack.LinkedStack;

public class BalanceChecker {
	public static void main(String[] args) throws Exception {
		System.out.println("Balance Checker - checks if there is all the brackets are closed or not !!!");
		System.out.println(check("(){}["));
	}

	public static boolean check(String str) throws Exception {
		LinkedStack stack = new LinkedStack();

		for (int i = 0; i < str.length(); i++) {
			char x = str.charAt(i);

			if (x == '(' || x == '[' || x == '{') {
				stack.push(x);
				continue;
			}

			if (stack.isEmpty()) {
				return false;
			}

			char y;

			switch (x) {
			case ')': {
				y = stack.pop();
				if (y == '{' || y == '[')
					return false;
				break;
			}
			case '}': {
				y = stack.pop();
				if (y == '(' || y == '[')
					return false;
				break;
			}
			case ']': {
				y = stack.pop();
				if (y == '{' || y == '(')
					return false;
				break;
			}
			}
		}

		return stack.isEmpty();
	}
}
