package com.cdac.acts.main;

import com.cdac.acts.interfaces.I1;
import com.cdac.acts.interfaces.I2;

public class MainInterfaces implements I1, I2
{
	@Override
	public Integer add(Number a, Number b)
	{
		//Integer c = (Integer)a + (Integer)b;
		return a.intValue()+b.intValue();  //co-varient
	}
	
	public static void main(String args[])
	{
		MainInterfaces mainInterfaces = new MainInterfaces();
		System.out.println("Addition of 2 and 3 is " + mainInterfaces.add(2, 3));
	}
}
