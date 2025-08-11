package com.cdac.acts.comparators;

import java.util.Comparator;

import com.cdac.acts.classes.Accounts;
public class AccNameComparator implements Comparator <Accounts>
{
	@Override
	public int compare(Accounts acc1, Accounts acc2)
	{
		return acc1.getAccName().compareTo(acc2.getAccName());
	}
}
