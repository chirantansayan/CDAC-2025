package com.cdac.acts.classes;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class MainMobilePhone
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		List<MobilePhone> list = new ArrayList<>();
		MobilePhone mp = new MobilePhone();
		
		char ch;
		do
		{
			System.out.print("Enter mobile Serial Number: ");
			String serialNo = scan.nextLine();
			System.out.print("Enter mobile Brand: ");
			String brand = scan.nextLine();
			System.out.print("Enter mobile OS: ");
			String os = scan.nextLine();
			System.out.print("Enter mobile Color: ");
			String color = scan.nextLine();
			System.out.print("Enter mobile Price: ");
			double price = scan.nextDouble();
			System.out.print("Enter mobile RAM: ");
			int ram = scan.nextInt();
			System.out.print("Enter mobile Weight: ");
			float weight = scan.nextFloat();
			mp = new MobilePhone(serialNo, brand, os, color, price, ram, weight);
			list.add(mp);
			
			System.out.print("\nDo you want to continue(y/n): ");
			ch = scan.next().charAt(0);
			scan.nextLine();
		}while(ch != 'n');
		
		System.out.println("\nPhone list sorted by Color is :-");
		list.stream().sorted(Comparator.comparing(MobilePhone::getColor).thenComparing(MobilePhone::getWeight)).forEach(System.out::println);
		
		System.out.println("\nSet of mobile phones is :-");
		Set<MobilePhone> phoneSet = list.stream().collect(Collectors.toSet());
		phoneSet.forEach(System.out::println);
		
		System.out.println("\nPhone filter is :-");
		list.stream().filter(iPhone -> iPhone.getSerialNo().substring(0, 2).equalsIgnoreCase("2A")
								&& iPhone.getBrand().equalsIgnoreCase("Apple")
								&& iPhone.getOs().equalsIgnoreCase("iOS")
								&& iPhone.getColor().equalsIgnoreCase("Red")
								&& iPhone.getPrice() > 60000
								&& iPhone.getRam() > 8
								&& iPhone.getWeight() < 120).forEach(System.out::println);
		scan.close();
	}
}
