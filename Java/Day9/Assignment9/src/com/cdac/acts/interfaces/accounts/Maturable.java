package com.cdac.acts.interfaces.accounts;

import java.text.ParseException;

public interface Maturable 
{
	double calculateMaturityAmount(double rate) throws ParseException;
}
