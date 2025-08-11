package com.cdac.acts.classes;

public class Division {
	public static Integer division(Integer num1, Integer num2) throws ArithmeticException {
		if (num2 == 0) {
			throw new ArithmeticException("Division By ZERO!");
		} else if (num1 < num2) {
			return 0;
		} else if (num1 == num2) {
			return 1;
		} else if (num1 < 0) {
			num1 = num1 - num1 - num1;
		}
		if (num2 < 0) {
			num2 = num2 - num2 - num2;
		}
		return 1 + division(num1 - num2, num2);
	}

	public static void main(String... args) {

		System.out.println(division(5, 2));
		try {
			System.out.println(division(2, 0));
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println(division(2, 5));
		System.out.println(division(-2, 5));
		System.out.println("-" + division(2, -5));
		System.out.println(division(2, 2));
		System.out.println(division(-2, -5));

	}
}
