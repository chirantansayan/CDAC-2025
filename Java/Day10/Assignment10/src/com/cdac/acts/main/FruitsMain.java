package com.cdac.acts.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cdac.acts.fruits.Fruits;

public class FruitsMain 
{
	public static void main(String []args) 
	{
		List <Fruits> arraylist = new ArrayList<>();
		arraylist.add(new Fruits("Banana","Yellow",60,12));
		arraylist.add(new Fruits("Apple","Red",80.33,10));
		arraylist.add(new Fruits("Strawberry","Red",100.66,20));
		arraylist.add(new Fruits("Watermellon","Green",40,5));
		System.out.println("*****************************Before Removal: \n "+arraylist);
		arraylist.remove(3);
		System.out.println("******************************After Removal of index 3: \n"+arraylist);
         
		
		String str1,str2;
		double price;
		int qty;
		System.out.println("Enter Details of fruit i.e. name,colour, price,qty :");
		Scanner sc = new Scanner(System.in);
		str1= sc.nextLine();
		str2= sc.nextLine();
		price=sc.nextDouble();
		qty=sc.nextInt();
		arraylist.add(new Fruits(str1,str2,price,qty));
		System.out.println("\n" + arraylist);
		
	}
}
