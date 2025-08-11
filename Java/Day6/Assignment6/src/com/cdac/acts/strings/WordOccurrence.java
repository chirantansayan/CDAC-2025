package com.cdac.acts.strings;

import java.util.Scanner;

public class WordOccurrence
{
	public static boolean wordCheck(String word)
	{
		boolean counter = true;		
		for(int i=0; i<word.length(); i++)
		{
			if(!(word.charAt(i)>=65 && word.charAt(i)<=122))
			{
				counter = false;
				break;
			}
		}
		return counter;
	}

	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		String str;
		System.out.print("Enter a String: ");
		str = scan.nextLine();
		
		int ctr = 0;
		String array[] = str.split(" ");
		for(int i=0; i<array.length; i++)
		{
			boolean result = wordCheck(array[i]);
			if(result)
			{
				ctr = ctr + 1;
			}
		}
		System.out.println("The occurrences of words are:- " + ctr);
		scan.close();
	}
}
