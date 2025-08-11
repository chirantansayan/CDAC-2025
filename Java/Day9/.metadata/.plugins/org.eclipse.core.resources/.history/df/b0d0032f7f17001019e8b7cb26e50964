package com.cdac.acts.classes.employees;

public class Employee 
{
	protected int empid;
	protected String name;
	protected double salary;
	protected Address address;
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
	public void calcSal(float rate) {}

	@Override
	public String toString() {
		return "Employee ID = " + empid 
				+ "\nEmployee Name = " + name 
				+ "\nEmployee Salary = " + salary 
				+ "\nEmployee Address = " + address;
	}
}
