package com.cdac.acts.enummeration;

public enum Course 
{
	DAC("Postgraduate diploma in Advanced Computing"),
	DESD("Postgraduate diploma in Embedded System Design"),
	DVLSI("Postgraduate diploma in VLSI Integration ");
	private String string;

	private Course(String string) 
	{
		this.string = string;
	}
	public String getvalue()
	{
		return string;
	}
}
