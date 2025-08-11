package com.cdac.acts.strings;

import java.util.Scanner;

public class WordPresent {
	public static boolean Word(String str1)
	{
		boolean counter = true;		
		for(int i = 0; i<str1.length(); i++)
		{
			if(!(str1.charAt(i)>=65 && str1.charAt(i)<=122))
			{
				counter = false;
				break;
			}
		}
		return counter;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String str;
		int ctr =0;
		System.out.println("Enter a String: ");
		str = scanner.nextLine();
		
		String array[] = str.split(" ");
		for(int i = 0; i<array.length; i++)
		{
			boolean result = Word(array[i]);
			if (result)
			{
				ctr = 1;
				System.out.println("Word is Present");
				break;
			}
		}
		if (ctr == 0)
		{
			System.out.println("Word not Present");
		}
		
		scanner.close();
		}
}
