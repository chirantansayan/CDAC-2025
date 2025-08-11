package com.cdac.acts.person;

import java.time.LocalDate;

public class Person 
{
	private String aadhaar;
	private String name;
	private String dob;
	private Address address;
	
	public Person() 
	{
		this.aadhaar = "";
		this.name = "";
		this.dob = "0000-00-00";
		this.address = null;
	}
	public Person(String aadhaar, String name, String dob, Address address) 
	{
		this.aadhaar = aadhaar;
		this.name = name;
		this.dob = dob;
		this.address = address;
	}
	
	public static void CalcAge(Person person) 
	{
		int year1 = 0, year2 = 0, age = 0;
		LocalDate localDate = LocalDate.parse(person.dob);
		
		year1 = localDate.getYear();
		localDate  = LocalDate.now();
		year2 = localDate.getYear();
		age = year2 - year1;
		
		if (age > 100)
		{
			System.out.println("Age is above 100 years");
		}
		else 
		{
			System.out.println("Age is below 100 years");
		}
	}
	public static void bornBefore(Person person)
	{
		LocalDate localDate1 = LocalDate.parse(person.dob);
		LocalDate localDate2 = LocalDate.parse("1947-08-15");
		if(localDate1.isBefore(localDate2))
		{
			System.out.println("Born Before 15 August 1947");
		}
		else 
		{
			System.out.println("Born After 15 August 1947");
		}
	}
	@Override
	public String toString()
	{
		return "Person aadhaar=" + aadhaar 
				+ "\n name=" + name 
				+ "\n dob=" + dob 
				+ "\n address=" + address ;
	}
}
