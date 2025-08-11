package com.cdac.acts.classes;

import java.util.Scanner;

public class FirstClass
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter two numbers: ");
		int num1 = scan.nextInt();
		int num2 = scan.nextInt();
		
		System.out.println("Division is " + num1/num2);
		scan.close();
	}
}
