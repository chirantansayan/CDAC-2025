package com.cdac.acts.classes;

import com.cdac.acts.enums.ShoeType;

public class ShoeGallery 
{
	private int shoeId;
	private String name;
	private String brand;
	private int ratings;
	private double price;
	private boolean availableingallery;
	private ShoeType shoetype;
	private static int shoegen = 100;
	public ShoeGallery() {
		super();
	}
	public ShoeGallery(String name, String brand, int ratings, double price, boolean availableinGallery, ShoeType shoetype) {
		super();
		this.shoeId = shoegen++;
		this.name = name;
		this.brand = brand;
		this.ratings = ratings;
		this.price = price;
		this.availableingallery = availableinGallery;
		this.shoetype = shoetype;
	}
	public int getShoeId() {
		return shoeId;
	}
	public void setShoeId(int shoeId) {
		this.shoeId = shoeId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getRatings() {
		return ratings;
	}
	public void setRatings(int ratings) {
		this.ratings = ratings;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public boolean isAvailableingallery() {
		return availableingallery;
	}
	public void setAvailableingallery(boolean availableingallery) {
		this.availableingallery = availableingallery;
	}
	public ShoeType getShoetype() {
		return shoetype;
	}
	public void setShoetype(ShoeType shoetype) {
		this.shoetype = shoetype;
	}
	@Override
	public String toString() {
		return "ShoeGallery [shoeId=" + shoeId + ", name=" + name + ", brand=" + brand + ", ratings=" + ratings
				+ ", price=" + price + ", availableingallery=" + availableingallery + ", shoetype=" + shoetype + "]";
	}
}
