package com.cdac.acts.classes;

import java.util.Scanner;

import com.cdac.acts.interfaces.Stack;

public class MainStackOp
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = scan.nextLine();
		
		Stack stack = new StackOp();
		for(int i=0; i<str.length(); i++)
		{
			stack.push(str.charAt(i));
		}
		for(int i=0; i<str.length(); i++)
		{
			stack.pop(str.charAt(i));
		}
		
		System.out.println(stack.isEmpty());
		
		scan.close();
	}
}
