package com.cdac.acts.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cdac.acts.classes.ShoeGallery;
import com.cdac.acts.enums.ShoeType;
import com.cdac.acts.exceptions.RatingsException;

public class ShoeTester {
	public static void main(String[] args) {
		try (Scanner scan = new Scanner(System.in)) {
			String name;
			String brand;
			int ratings;
			double price;
			boolean availableingallery;
			String shoetype;
			String choice;

			List<ShoeGallery> shoegallery = new ArrayList<ShoeGallery>();

			do {
				System.out.println("Enter name of Shoe :");
				name = scan.next();
				System.out.println("Enter brand of Shoe");
				brand = scan.next();
				System.out.println("Enter rating of Shoe");
				ratings = scan.nextInt();
				try
				{
					if(ratings < 1 || ratings  > 10 )
					{
						throw new RatingsException("Error: Rating not in between 1 and 10!");
					}
				}
				catch(RatingsException r)
				{
					r.printStackTrace();
				}
				System.out.println("Enter price of Shoe");
				price = scan.nextDouble();
				System.out.println("Enter availablity of Shoe (True/False)");
				availableingallery = scan.nextBoolean();
				System.out.println("Enter Type of Shoe :");
				shoetype = scan.next();
				System.out.println("Do you want to continue(y/n)");
				choice = scan.next();
			} while (!choice.equalsIgnoreCase("n"));
			
			shoegallery.add(new ShoeGallery(name, brand, ratings, price, availableingallery, ShoeType.valueOf(shoetype)));
		}
	}
}
