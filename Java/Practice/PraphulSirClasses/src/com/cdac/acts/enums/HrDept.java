package com.cdac.acts.enums;

public enum HrDept 
{
	HR("Human Resource"),
	SW("Software Developement");

	private String string;
	HrDept(String string) 
	{
		this.string = string;
	}
	
	public String getValue()
	{
		return string;
	}
}
