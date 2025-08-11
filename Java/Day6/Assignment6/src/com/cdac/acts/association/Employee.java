package com.cdac.acts.association;

public class Employee 
{
	private int empid;
	private String name;
	private double salary;
	private Address address;
	public Employee() 
	{
		this.empid = 0;
		this.name = "";
		this.salary = 0.0;
		this.address = null;
	}
	public Employee(int empid, String name, double salary, String houseNo, String laneNo, String area, String pincode) 
	{
		this.empid = empid;
		this.name = name;
		this.salary = salary;
		this.address = new Address(houseNo,laneNo,area,pincode);
	}
	public String toString() {
		return "Employee ID = " + empid 
				+ "\nEmployee Name = " + name 
				+ "\nEmployee Salary = " + salary 
				+ "\nEmployee Address = " + address;
	}
}
