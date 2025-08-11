package com.cdac.acts.main;

import java.util.Scanner;

import com.cdac.acts.classes.Fruit;

public class MainFruit
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		Fruit fruit = new Fruit();
		
		System.out.print("How many fruits do you want to add: ");
		int size = scan.nextInt();
		scan.nextLine();
		
		System.out.println("Enter fruits :-");
		for(int i=0; i<size; i++)
		{
			System.out.print("\nFruit name: ");
			String name = scan.nextLine();
			System.out.print("Fruit color: ");
			String color = scan.nextLine();
			System.out.print("Fruit price: ");
			double price = scan.nextDouble();
			System.out.print("Fruit quantity: ");
			int quantity = scan.nextInt();
			scan.nextLine();
			fruit.addList(name, color, price, quantity);
		}
		
		fruit.printList();
		System.out.print("\n\nEnter which fruit to remove(1st, 2nd, ...so on): ");
		int index = scan.nextInt();
		fruit.removeList(index);
		fruit.printList();
		scan.close();
	}
}
