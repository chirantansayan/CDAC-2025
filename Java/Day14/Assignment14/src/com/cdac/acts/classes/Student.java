package com.cdac.acts.classes;

public class Student extends StudentKey
{
	private int rollNo;
	private String standard;
	private String division;
	private String name;
	
	public Student()
	{
		this.rollNo = 0;
		this.standard = "NULL";
		this.division = "NULL";
		this.setName("NULL");
	}
	public Student(int rollNo, String name, String division, String standard)
	{
		super(rollNo, division, standard);
		this.rollNo = rollNo;
		this.standard = standard;
		this.division = division;
		this.setName(name);
	}
	
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	
	@Override
	public String toString()
	{
		return "RollNo: " + this.rollNo
				+ "\nName: " + this.name
				+ "\nDivision: " + this.division
				+ "\nStandard: " + this.standard;
	}
}
