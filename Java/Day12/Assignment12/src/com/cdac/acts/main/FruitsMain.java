package com.cdac.acts.main;

import java.util.Scanner;

import com.cdac.acts.classes.Fruit;

public class FruitsMain
{
	public static void main(String args[])
	{
		try(Scanner scan = new Scanner(System.in))
		{
			Fruit fruit = new Fruit();
			char ch;
			int choice;
			do
			{
				System.out.println("1. Add Fruit\r\n" + "2. Print all Fruits\r\n" + "3. Sort by Color\r\n"
						+ "4. Sort by Quantity\r\n" + "5. Sort by Price\r\n");
				System.out.println("Please enter your choice");
				choice = scan.nextInt();
				scan.nextLine();

				switch (choice)
				{
				case 1:
				{
					System.out.println("Enter fruits :-");
					System.out.print("\nFruit name: ");
					String name = scan.nextLine();
					System.out.print("Fruit color: ");
					String color = scan.nextLine();
					System.out.print("Fruit price: $");
					double price = scan.nextDouble();
					System.out.print("Fruit quantity: ");
					int quantity = scan.nextInt();
					scan.nextLine();
					fruit.addList(name, color, price, quantity);
					break;
				}
				case 2:
				{
					fruit.printList();
					break;
				}
				case 3:
				{
					fruit.sortColor();
					break;
				}
				case 4:
				{
					fruit.sortQuantity();
					break;
				}
				case 5:
				{
					fruit.sortPrice();
					break;
				}
				default :
				{
					System.out.println("Wrong choice!");
				}
				}
				System.out.print("\nDo you want to continue(y/n): ");
				ch = scan.next().charAt(0);
			} while (ch != 'n');
		}
	}
}
