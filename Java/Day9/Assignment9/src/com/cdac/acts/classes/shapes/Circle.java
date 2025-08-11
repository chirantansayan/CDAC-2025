package com.cdac.acts.classes.shapes;

import com.cdac.acts.interfaces.shapes.Drawable;
import com.cdac.acts.interfaces.shapes.ShapeImpl;

public class Circle implements ShapeImpl,Drawable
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
		double area = PI * this.radius * this.radius;
		return area;
	}
	@Override
	public double calculatePerimeter()
	{
		double perimeter = 2 * PI * this.radius;
		return perimeter;
	}
	@Override
	public void draw()
	{
		System.out.println("Circle Drawn!");
	}
}
