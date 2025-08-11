package com.cdac.acts.employee;

import java.time.LocalDate;

import com.cdac.acts.enummeration.Dept;

public class Employee
{
	private long empid;
	private String name;
	private double salary;
	private String dob;
	private String doj;
	private Dept dept;
	
	public Employee()
	{
		this.empid = 0;
		this.name = "";
		this.salary = 0;
		this.dob = "0000-00-00";
		this.doj = "0000-00-00";
		this.dept = null;
	}
	public Employee(long empid, String name, double salary, String dob, String doj, Dept dept)
	{
		this.empid = empid;
		this.name = name;
		this.salary = salary;
		this.dob = dob;
		this.doj = doj;
		this.dept = dept;
	}
	
	@Override
	public String toString()
	{
		return "\nThat Employee's details are :-" 
				+ "\nCurrent Salary = " + salary
				+ "\nDate of Birth = " + dob
				+ "\nDate of Joining = " + doj
				+ "\nDepartment = " + dept.getValue();
	}
	public void gratuity()
	{
		int yearsOfService = 0, current = 0, joined = 0;
		double grat = 0;
		LocalDate curr = LocalDate.now();
		LocalDate join = LocalDate.parse(this.doj);
		
		current = curr.getYear();
		joined = join.getYear();
		yearsOfService = current - joined;
		
		if(yearsOfService >= 5)
		{
			grat = (15 * this.salary * yearsOfService) / 30;
			System.out.println("\nThe employee " + this.empid 
								+ "-" + this.name + " is eligible for Gratuity = " + grat);
		}
		else
		{
			System.out.println("\nEmployee is NOT eligible for Gratuity!");
		}
	}
}
