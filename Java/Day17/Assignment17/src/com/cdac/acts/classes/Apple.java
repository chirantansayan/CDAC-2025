package com.cdac.acts.classes;

public class Apple implements Comparable<Apple>
{
	private float weight;
	private String color;
	private String taste;
	
	public Apple() {
		super();
	}
	public Apple(float weight, String color, String taste) {
		super();
		this.weight = weight;
		this.color = color;
		this.taste = taste;
	}
	public float getWeight() {
		return weight;
	}
	public void setWeight(float weight) {
		this.weight = weight;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getTaste() {
		return taste;
	}
	public void setTaste(String taste) {
		this.taste = taste;
	}
	
	@Override
	public String toString() {
		return "Apple [weight=" + weight + ", color=" + color + ", taste=" + taste + "]";
	}
	@Override
	public int compareTo(Apple apple)
	{
		if(this.weight > apple.weight)
		{
			return 1;
		}
		else if(this.weight < apple.weight)
		{
			return -1;
		}
		else
		{
			return 0;
		}
	}
}
