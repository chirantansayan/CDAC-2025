package com.cdac.acts.main;

import java.util.Scanner;

import com.cdac.acts.pojo.SinglyLinkedList;

public class SinglyMain
{
	public static void main(String args[])
	{
		try(Scanner scan = new Scanner(System.in))
		{
			SinglyLinkedList singlyList = new SinglyLinkedList();
			int element = 0;
			System.out.println("Enter some elements in the Singly Linked List :-");
			
			element = scan.nextInt();
			singlyList.addLast(element);
			element = scan.nextInt();
			singlyList.addLast(element);
			element = scan.nextInt();
			singlyList.addLast(element);
			element = scan.nextInt();
			singlyList.addLast(element);
			element = scan.nextInt();
			singlyList.addLast(element);
			element = scan.nextInt();
			singlyList.addLast(element);
			
			try
			{
				System.out.print("\nThe Singly Linked List is: ");
				singlyList.list();
				
				try
				{
					System.out.print("\nEnter a number to check if Sum of any pairs of Singly Linked List results to it: ");
					element = scan.nextInt();
					singlyList.getPairsSum(element);
				}
				catch(RuntimeException r)
				{
					r.printStackTrace();
				}
				
				try
				{
					System.out.print("\nEnter an element to remove all its occurences from Singly Linked List: ");
					element = scan.nextInt();
					singlyList.removeAll(element);
					
					System.out.print("\nThe Singly Linked List after removing " + element + " is: ");
					singlyList.list();
				}
				catch(RuntimeException r)
				{
					r.printStackTrace();
				}
			}
			catch(RuntimeException r)
			{
				r.printStackTrace();
			}
		}
	}
}
