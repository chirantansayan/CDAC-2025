package com.cdac.acts.enums;

public enum Degrees
{
	CSE("Computer Science Engineering"),
	ENTC("Electronics and Tele-Communication"),
	IT("Information Technology"),
	EEE("Electrical and Electronics"),
	ME("Mechanical Engineering"),
	CE("Civil Engineering");
	
	String value;
	
	private Degrees(String value)
	{
		this.value = value;
	}
	public String getValue()
	{
		return value;
	}
}
