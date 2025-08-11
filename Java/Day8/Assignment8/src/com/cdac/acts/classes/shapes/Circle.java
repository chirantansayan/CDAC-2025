package com.cdac.acts.classes.shapes;

import com.cdac.acts.classes.Shape;

public class Circle extends Shape
{
	private float radius;
	
	public Circle()
	{
		this.radius = 0;
	}
	public Circle(float radius)
	{
		this.radius = radius;
	}
	
	@Override
	public double calculateArea()
	{
		double area = 3.141 * this.radius * this.radius;
		return area;
	}
	@Override
	public double calculatePerimeter()
	{
		double perimeter = 2 * 3.141 * this.radius;
		return perimeter;
	}
	
	public void draw()
	{
		System.out.println("Circle Drawn!");
	}
}
