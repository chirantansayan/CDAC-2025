package com.cdac.acts.linkedList;

import java.util.LinkedList;
import java.util.List;

public class LinkedOperations
{
	private int number;
	private String name;
	
	public LinkedOperations()
	{
		number = 0;
		name = "NULL";
	}
	public LinkedOperations(int number, String name)
	{
		this.number = number;
		this.name = name;
	}
	
	@Override
	public String toString()
	{
		return number + "\t" + name + "\n";
	}
	
	public static void main(String args[])
	{
		List<LinkedOperations> list = new LinkedList<>();
		LinkedOperations op = new LinkedOperations(101, "Sandy");
		
		list.add(op);
		op = new LinkedOperations(102, "Candy");
		list.add(op);
		op = new LinkedOperations(103, "Brandy");
		list.add(op);
		System.out.println(list);
		
		System.out.println("\n" + list.get(1));
		op = new LinkedOperations(101, "Dandy");
		list.set(0, op);
		System.out.println("\n" + list);
		
		list.remove(2);
		System.out.println("\n" + list);
	}
}
