package com.cdac.acts.stock;

import java.util.Arrays;
import java.util.Scanner;

public class MainItem
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("How many items to add ?: ");
		int size = scan.nextInt();
		Item[] stockItems = new Item[size];
		Item[] custItems = new Item[size];
		
		long itemCode = 0;
		String itemName = "";
		double price = 0;
		int quantity = 0;
		System.out.println("Add all the items for Stock below :-");
		for(int i=0; i<size; i++)
		{
			System.out.print("Enter Item code: ");
			itemCode = scan.nextLong();
			System.out.print("Enter Item name: ");
			itemName = scan.next();
			System.out.print("Enter Item price: ");
			price = scan.nextDouble();
			System.out.print("Enter Item quantity: ");
			quantity = scan.nextInt();
			System.out.println();
			stockItems[i] = new Item(itemCode, itemName, price, quantity);
			custItems[i] = new Item();
		}
		
		String ch = "";
		int choice = 0;
		do
		{
			System.out.println("------------------------ Menu -------------------------"
					+ "\n1. Display Stock"
					+ "\n2. Buy Item by item Code"
					+ "\n3. Display Bill"
					+ "\n-------------------------------------------------------"
					+ "\nEnter your choice: ");
			choice = scan.nextInt();
			
			switch(choice)
			{
			case 1:
			{
				System.out.println("\nAll items in stock are :-");
				System.out.println(Arrays.toString(stockItems));
				break;
			}
			case 2:
			{
				System.out.print("\nEnter the item Code you want to purchase: ");
				itemCode = scan.nextLong();
				Item.purchase(stockItems, custItems, itemCode);
				break;
			}
			case 3:
			{
				System.out.println("\nAll the items purchased by you are :-");
				Item.bill(custItems);
				break;
			}
			default:
			{
				System.out.println("\nWrong Choice!");
			}
			}
			
			System.out.print("\nDo you want to continue(y/n): ");
			ch = scan.next();
		}while(!ch.equalsIgnoreCase("n"));
		
		scan.close();
	}
}
