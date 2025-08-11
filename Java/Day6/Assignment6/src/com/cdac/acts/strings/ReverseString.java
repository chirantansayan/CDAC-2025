package com.cdac.acts.strings;

import java.util.Scanner;

public class ReverseString
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		String input;
		System.out.print("Enter a sentence: ");
		input = scan.nextLine();
		
		char[] array = new char[input.length()];
		for(int i=0; i<input.length(); i++)
		{
			int index = input.length()-i-1;
			array[i] = input.charAt(index);
		}
		
		System.out.print("The reversed sentence is:- ");
		for(int j=0; j<input.length(); j++)
		{
			System.out.print(array[j]);
		}
		scan.close();
	}
}
