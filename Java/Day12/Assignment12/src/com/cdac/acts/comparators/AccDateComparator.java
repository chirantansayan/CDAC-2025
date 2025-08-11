package com.cdac.acts.comparators;

import java.util.Comparator;

import com.cdac.acts.classes.Accounts;
public class AccDateComparator implements Comparator <Accounts>
{
	@Override
	public int compare(Accounts acc1, Accounts acc2)
	{
		return acc1.getDateOfOpening().compareTo(acc2.getDateOfOpening());
	}
}
