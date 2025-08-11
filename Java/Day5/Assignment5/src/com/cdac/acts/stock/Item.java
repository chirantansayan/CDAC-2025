package com.cdac.acts.stock;

public class Item
{
	private long itemCode;
	private String itemName;
	private double price;
	private int quantity;
	
	public Item()
	{
		this.itemCode = 0;
		this.itemName = "";
		this.price = 0;
		this.quantity = 0;
	}
	public Item(long itemCode, String itemName, double price, int quantity)
	{
		this.itemCode = itemCode;
		this.itemName = itemName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public long getItemCode()
	{
		return itemCode;
	}
	public String getItemName()
	{
		return itemName;
	}
	public double getPrice()
	{
		return price;
	}
	public int getQuantity()
	{
		return quantity;
	}
	
	@Override
	public String toString()
	{
		return "Item name = " + itemName
				+ "\nItem code = " + itemCode
				+ "\nItem price = " + price
				+ "\nItem quantity = " + quantity;
	}
	
	public static void purchase(Item[] stockItems, Item[] custItems, long itemCode)
	{
		int ctr = 0;
		for(int i=0; i<stockItems.length; i++)
		{
			if(itemCode == stockItems[i].itemCode && stockItems[i].quantity > 0)
			{
				custItems[i].itemCode = stockItems[i].itemCode;
				custItems[i].itemName = stockItems[i].itemName;
				custItems[i].price = stockItems[i].price;
				custItems[i].quantity++;
				stockItems[i].quantity--;
				System.out.println("Purchase successful.");
				ctr = 1;
				break;
			}
		}
		if(ctr == 0)
		{
			System.out.println("Item Not Found! or Out of Stock!");
		}
	}
	public static void bill(Item[] custItems)
	{
		double billAmount = 0;
		for(int i=0; i<custItems.length; i++)
		{
			if(custItems[i].itemCode != 0)
			{
				System.out.println("\nPurchased item name = " + custItems[i].itemName
									+ "\nPurchased item code = " + custItems[i].itemCode
									+ "\nPurchased item price = " + custItems[i].price
									+ "\nPurchased item quantity = " + custItems[i].quantity);
				billAmount = billAmount + (custItems[i].price * custItems[i].quantity);
			}
		}
		System.out.println("\nThe total bill is :-"
							+ "\n ₹" + billAmount);
	}
}
