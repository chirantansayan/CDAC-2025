package com.cdac.acts.main;

import java.util.Scanner;

import com.cdac.acts.classes.shapes.*;
import com.cdac.acts.interfaces.shapes.ShapeImpl;

public class MainShape
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		double area, perimeter;
		char ch;
		int choice;
		do
		{
			System.out.print("------------------- Menu -------------------"
							+ "\n1. Circle"
							+ "\n2. Rectangle"
							+ "\n--------------------------------------------"
							+ "\nEnter your choice: ");
			choice = scan.nextInt();
			
			switch(choice)
			{
			case 1:
			{
				System.out.print("\nEnter radius of Circle: ");
				float radius = scan.nextFloat();
				ShapeImpl circle = new Circle(radius);
				Circle circ = (Circle) circle;
				
				area = circ.calculateArea();
				perimeter = circ.calculatePerimeter();
				System.out.println("Area of Circle = " + area
						           + "\nPerimeter of Circle = " + perimeter);
				circ.draw();
				break;
			}
			case 2:
			{
				System.out.print("\nEnter length of Rectangle: ");
				float length = scan.nextFloat();
				System.out.print("Enter breadth of Rectangle: ");
				float breadth = scan.nextFloat();
				ShapeImpl rectangle = new Rectangle(length, breadth);
				Rectangle rect = (Rectangle) rectangle;
				
				area = rect.calculateArea();
				perimeter = rect.calculatePerimeter();
				System.out.println("Area of Rectangle = " + area
				           + "\nPerimeter of Rectangle = " + perimeter);
				rect.draw();
				break;
			}
			default:
			{
				System.out.println("Wrong choice entered!");
			}
			}
			
			System.out.print("\nDo you want to Continue(y/n): ");
			ch = scan.next().charAt(0);
		}while(ch != 'n');
		scan.close();
	}
}
