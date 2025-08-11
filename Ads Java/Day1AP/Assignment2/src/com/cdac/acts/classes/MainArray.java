package com.cdac.acts.classes;

import java.util.Scanner;

import com.cdac.acts.interfaces.Stack;

public class MainArray
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		Stack stack = new ArrayStack();
		int element, choice;
		char ch;
		
		do
		{
			System.out.print("-------------- Stack Ops --------------"
								+ "\n1. Push"
								+ "\n2. Pop"
								+ "\n3. Peek"
								+ "\n4. IsEmpty"
								+ "\n5. IsFull"
								+ "\n6. Exit"
								+ "\n-------------------------------------"
								+ "\nEnter your choice: ");
			choice = scan.nextInt();
			
			switch(choice)
			{
			case 1:
			{
				System.out.print("\nEnter the element of ArrayStack: ");
				element = scan.nextInt();
				try
				{
					stack.push(element);
				}
				catch(RuntimeException r)
				{
					r.printStackTrace();
				}
				break;
			}
			case 2:
			{
				try
				{
					int temp = stack.pop();
					System.out.println("\nPopped element = " + temp);
				}
				catch(RuntimeException r)
				{
					r.printStackTrace();
				}
				break;
			}
			case 3:
			{
				try
				{
					int temp = stack.peek();
					System.out.println("\nYour Peek element = " + temp);
				}
				catch(RuntimeException r)
				{
					r.printStackTrace();
				}
				break;
			}
			case 4:
			{
				System.out.println("\nIs the stack EMPTY? = " + stack.isEmpty());
				break;
			}
			case 5:
			{
				System.out.println("\nIs the stack FULL? = " + stack.isFull());
				break;
			}
			case 6:
			{
				System.out.println("\nExited the program successfully!");
				System.exit(0);
			}
			default:
			{
				System.out.println("\nWrong choice entered!");
			}
			}
			
			System.out.print("\nDo you want to continue(y/n): ");
			ch = scan.next().charAt(0);
		}while(ch != 'n');
		
		scan.close();
	}
}
