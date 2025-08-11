package com.cdac.acts.employee;

import java.util.Scanner;

public class Employee
{
	private int empno;
	private String name;
	private double salary;
	private static int empgenrate = 1;
	
	public Employee()
	{
		empno = empgenrate;
		name = "";
		salary = 0D;
		empgenrate++;
	}
	public Employee(String name, double salary)
	{
		empno = empgenrate;
		this.name = name;
		this.salary = salary;
		empgenrate++;
	}
	
	public void printData()
	{
		System.out.println();
		System.out.println("Employee number = " + empno
						   + "\nEmployee name = " + name
						   + "\nEmployee salary = " + salary);
	}
	
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		Employee[] emp = new Employee[5];
		
		String name = "";
		double salary = 0D;
		System.out.println("Enter five employees :-");
		for(int i=0; i<5; i++)
		{
			System.out.print("Enter the employee name: ");
			name = scan.next();
			System.out.print("Enter the employee salary: ");
			salary = scan.nextDouble();
			emp[i] = new Employee(name, salary);
			System.out.println();
		}
		
		System.out.println("Employee details are :-");
		for(int i=0; i<5; i++)
		{
			emp[i].printData();
		}
		scan.close();
	}
}
