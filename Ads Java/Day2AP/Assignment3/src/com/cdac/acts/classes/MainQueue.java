package com.cdac.acts.classes;

import java.util.Scanner;

import com.cdac.acts.interfaces.MyQueue;

public class MainQueue
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		MyQueue queue = new Queue();
		int element, choice;
		char ch;
		
		do
		{
			System.out.print("-------------- Stack Ops --------------"
								+ "\n1. Offer"
								+ "\n2. Poll"
								+ "\n3. Peek"
								+ "\n4. IsEmpty"
								+ "\n5. Exit"
								+ "\n-------------------------------------"
								+ "\nEnter your choice: ");
			choice = scan.nextInt();
			
			switch(choice)
			{
			case 1:
			{
				System.out.print("\nEnter the element of Queue: ");
				element = scan.nextInt();
				try
				{
					queue.offer(element);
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
					int temp = queue.poll();
					System.out.println("\nPolled element = " + temp);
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
					int temp = queue.peek();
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
				System.out.println("\nIs the queue EMPTY? = " + queue.isEmpty());
				break;
			}
			case 5:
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
