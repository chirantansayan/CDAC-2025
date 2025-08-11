package com.cdac.acts.exceptions;

public class InvalidDateException extends RuntimeException
{
	private static final long serialVersionUID = -4929501646484980826L;

	public InvalidDateException()
	{
		super("Error: Cannot use future date as Feedback date!");
	}
}
