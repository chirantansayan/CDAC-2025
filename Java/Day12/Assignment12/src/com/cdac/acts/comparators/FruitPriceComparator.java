package com.cdac.acts.comparators;

import java.util.Comparator;

import com.cdac.acts.classes.Fruit;

public class FruitPriceComparator implements Comparator<Fruit>
{
	@Override
	public int compare(Fruit f1, Fruit f2)
	{
		return f1.getPrice().compareTo(f2.getPrice());
	}
}
