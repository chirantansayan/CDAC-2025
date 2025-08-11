package com.cdac.acts.classes;

import java.util.List;
import java.util.ArrayList;

public class Numbers
{
	private double number;
	private List<Numbers> arrayList = new ArrayList<>();
	
	public Numbers()
	{
		this.number = 0;
	}
	public Numbers(double number)
	{
		this.number = number;
	}
	
	public void addList(double number)
	{
		arrayList.add(new Numbers(number));
	}
	@SuppressWarnings("unlikely-arg-type")
	public void printList(double number)
	{
		System.out.println("Number " + number 
							+ " is present at index = " + arrayList.indexOf(number)
							+ "\nLast index of number " + number + " = " + arrayList.lastIndexOf(number));
	}
	public void sumOfList()
	{
		double sum = 0;
		for(int i=0; i<arrayList.size(); i++)
		{
			sum = sum + arrayList.get(i).number;
		}
		System.out.println("The sum of all numbers is = " + sum);
	}
}
