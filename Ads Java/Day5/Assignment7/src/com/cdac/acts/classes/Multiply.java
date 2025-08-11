package com.cdac.acts.classes;

public class Multiply {
	public static Double multiply(Double num1, Double num2) {
		if (num1 == 0 || num2 == 0) {
			return 0d;
		} else if (num1 == 1) {
			return num2;
		} else if (num2 == 1) {
			return num1;
		} else if (num1 < 0) {
			num1 = num1 - num1 - num1;
		}
		if (num2 < 0) {
			num2 = num2 - num2 - num2;
		}
		return num1 + multiply(num1, num2 - 1);
	}

	public static void main(String... args) {
		System.out.println(multiply(3d, 4d));
		System.out.println(multiply(8d, 0d));
		System.out.println(multiply(8d, 1d));
		System.out.println("-" + multiply(-3d, 4d));
		System.out.println("-" + multiply(3d, -4d));
		System.out.println(multiply(-3d, -4d));
		System.out.println(multiply(3.4, 4.0));
		System.out.println("-" + multiply(-3.4, 4.0));
		System.out.println("-" + multiply(3.4, -4.0));
		System.out.println(multiply(-3.4, -4.0));
	}
}
