package com.cdac.acts.classes;

public class MobilePhone
{
	private String serialNo;
	private String brand;
	private String os;
	private String color;
	private double price;
	private int ram;
	private float weight;
	
	public MobilePhone() {
		super();
	}
	public MobilePhone(String serialNo, String brand, String os, String color, double price, int ram, float weight) {
		super();
		this.serialNo = serialNo;
		this.brand = brand;
		this.os = os;
		this.color = color;
		this.price = price;
		this.ram = ram;
		this.weight = weight;
	}
	
	@Override
	public String toString() {
		return "MobilePhone [serialNo=" + serialNo + ", brand=" + brand + ", os=" + os + ", color=" + color + ", price="
				+ price + ", ram=" + ram + ", weight=" + weight + "]";
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public float getWeight() {
		return weight;
	}
	public void setWeight(float weight) {
		this.weight = weight;
	}
	public String getSerialNo() {
		return serialNo;
	}
	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getOs() {
		return os;
	}
	public void setOs(String os) {
		this.os = os;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	
	
}
