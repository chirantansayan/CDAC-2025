package com.cdac.acts.enummeration;

public enum Dept
{
	DEV("Development"),
	HR("Human Resources"),
	ACC("Accounting"),
	SA("Sales"),
	SU("Support");
	
	private String value;
	private Dept(String value)
	{
		this.value = value;
	}
	public String getValue()
	{
		return value;
	}
}
