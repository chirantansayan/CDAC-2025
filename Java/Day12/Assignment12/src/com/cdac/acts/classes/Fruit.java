package com.cdac.acts.classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.cdac.acts.comparators.FruitPriceComparator;
import com.cdac.acts.comparators.FruitQuantityComparator;

public class Fruit implements Comparable<Fruit>
{
	private String name;
	private String color;
	private Double price;
	private Integer quantity;
	private List<Fruit> arrayList = new ArrayList<>();
	
	public Fruit()
	{
		this.name = "Fruit";
		this.color = "Nothing";
		this.price = 0d;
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
	@Override
	public int compareTo(Fruit fruit)
	{
		return this.color.compareToIgnoreCase(fruit.color);
	}
	
	public Integer getQuantity()
	{
		return this.quantity;
	}
	public Double getPrice()
	{
		return this.price;
	}
	public void addList(String name, String color, double price, int quantity)
	{
		arrayList.add(new Fruit(name, color, price, quantity));
	}
	public void printList()
	{
		System.out.println(arrayList);
	}
	public void sortColor()
	{
		Collections.sort(arrayList);
	}
	public void sortQuantity()
	{
		Collections.sort(arrayList, new FruitQuantityComparator());
	}
	public void sortPrice()
	{
		Collections.sort(arrayList, new FruitPriceComparator());
	}
}
