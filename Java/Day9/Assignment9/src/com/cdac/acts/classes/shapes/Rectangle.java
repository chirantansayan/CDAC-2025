package com.cdac.acts.classes.shapes;

import com.cdac.acts.interfaces.shapes.Drawable;
import com.cdac.acts.interfaces.shapes.ShapeImpl;

public class Rectangle implements ShapeImpl,Drawable
{
	private float length;
	private float breadth;
	
	public Rectangle()
	{
		this.length = 0;
		this.breadth = 0;
	}
	public Rectangle(float length, float breadth)
	{
		this.length = length;
		this.breadth = breadth;
	}
	
	@Override
	public double calculateArea()
	{
		double area = this.length * this.breadth;
		return area;
	}
	@Override
	public double calculatePerimeter()
	{
		double perimeter = (this.length + this.breadth) * 2;
		return perimeter;
	}
	@Override
	public void draw()
	{
		System.out.println("Rectangle Drawn!");
	}
}
