package com.cdac.acts.classes;

import java.util.List;
import java.util.ArrayList;

public class Fruit
{
	private String name;
	private String color;
	private double price;
	private int quantity;
	private List<Fruit> arrayList = new ArrayList<>();
	
	public Fruit()
	{
		this.name = "Fruit";
		this.color = "Nothing";
		this.price = 0;
		this.quantity = 0;
	}
	public Fruit(String name, String color, double price, int quantity)
	{
		this.name = name;
		this.color = color;
		this.price = price;
		this.quantity = quantity;
	}
	
	@Override
	public String toString()
	{
		return "\nName of fruit is " + this.name
				+ "\nColor of fruit is " + this.color
				+ "\nPrice of fruit is $" + this.price + " per KG"
				+ "\nQuantity of fruit is " + this.quantity + "\n";
	}
	public void addList(String name, String color, double price, int quantity)
	{
		arrayList.add(new Fruit(name, color, price, quantity));
	}
	public void printList()
	{
		System.out.println(arrayList);
	}
	public void removeList(int index)
	{
		arrayList.remove(index-1);
	}
}
