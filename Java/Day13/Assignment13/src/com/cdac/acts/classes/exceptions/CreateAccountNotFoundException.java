package com.cdac.acts.classes.exceptions;

@SuppressWarnings("serial")
public class CreateAccountNotFoundException extends RuntimeException
{
	public CreateAccountNotFoundException(String message)
	{
		super(message);
	}
}
