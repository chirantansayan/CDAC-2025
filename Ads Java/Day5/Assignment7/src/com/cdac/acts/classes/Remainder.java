package com.cdac.acts.classes;

public class Remainder {
	public static Integer remain(Integer num1, Integer num2) throws ArithmeticException {
		if (num2 == 0) {
			throw new ArithmeticException("Error: Zero in Denominator!");
		} else if (num1 == 0 || num2 == 1) {
			return 0;
		} else if (num1 < 0) {
			num1 = num1 - num1 - num1;
		}
		if (num2 < 0) {
			num2 = num2 - num2 - num2;
		}
		if (num1 < num2) {
			return num1;
		}

		return remain(num1 - num2, num2);
	}

	public static void main(String args[]) {
		System.out.println(remain(8, 3));
		System.out.println(remain(0, 3));
		System.out.println(remain(8, 1));
		try {
			System.out.println(remain(8, 0));
		} catch (RuntimeException r) {
			System.out.println(r.getMessage());
			;
		}
		System.out.println(remain(7, 3));
		System.out.println(remain(-5, 3));
		System.out.println(remain(3, -2));
		System.out.println(remain(-3, -2));
	}
}
