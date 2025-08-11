package com.cdac.acts.builder;

import java.util.Scanner;

public class MobileFormat
{
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner (System.in);
		String phoneNo;
		System.out.print("Enter phone number: ");
		phoneNo = scanner.nextLine();
		
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append(phoneNo);
		if(stringBuilder.length() < 10)
		{
			System.out.println("Invalid Phone Number!");
			scanner.close();
			return ;
		}
		else
		{
			for(int i=0; i<16; i++)
			{
				if(i==0 && !(stringBuilder.charAt(i)=='+'))
				{
					stringBuilder.insert(0, "+91-");
				}
				else if((i==3 || i==7 || i==11) && !(stringBuilder.charAt(i)=='-'))
				{
					stringBuilder.insert(i, "-");
				}
			}
		}
		
		System.out.println("The phone number is = " + stringBuilder);
		scanner.close();
	}
}
