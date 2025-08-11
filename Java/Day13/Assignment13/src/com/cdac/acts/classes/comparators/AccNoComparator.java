package com.cdac.acts.classes.comparators;

import java.util.Comparator;

import com.cdac.acts.classes.Account;

public class AccNoComparator implements Comparator<Account> {
	@Override
	public int compare(Account acc1, Account acc2) {
		return acc2.getAccNo().compareTo(acc1.getAccNo());
	}
}
