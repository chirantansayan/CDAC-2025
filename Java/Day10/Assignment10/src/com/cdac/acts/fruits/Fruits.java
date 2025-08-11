package com.cdac.acts.fruits;

public class Fruits 
{
	private String name;
	private String colour;
	private double price;
	private int quantity;
	public Fruits() 
	{
		super();
	}
	public Fruits(String name, String colour, double price, int quantity) 
	{
		super();
		this.name = name;
		this.colour = colour;
		this.price = price;
		this.quantity = quantity;
	}
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public String getColour() 
	{
		return colour;
	}
	public void setColour(String colour) 
	{
		this.colour = colour;
	}
	public double getPrice() 
	{
		return price;
	}
	public void setPrice(double price) 
	{
		this.price = price;
	}
	public int getQuantity() 
	{
		return quantity;
	}
	public void setQuantity(int quantity) 
	{
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "Fruits [name=" + name 
				+ "\n colour=" + colour 
				+ "\n price=" + price 
				+ "\n quantity=" 
				+ quantity + "]";
	}
}
