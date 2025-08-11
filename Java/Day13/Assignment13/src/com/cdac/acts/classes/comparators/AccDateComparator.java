package com.cdac.acts.classes.comparators;

import java.util.Comparator;

import com.cdac.acts.classes.Account;
public class AccDateComparator implements Comparator <Account>
{
	@Override
	public int compare(Account acc1, Account acc2)
	{
		return acc1.getDateOfOpening().compareTo(acc2.getDateOfOpening());
	}
}
