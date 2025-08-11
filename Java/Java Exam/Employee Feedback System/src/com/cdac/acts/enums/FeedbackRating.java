package com.cdac.acts.enums;

public enum FeedbackRating
{
	OUTSTANDING(5),
	VERY_GOOD(4),
	GOOD(3),
	NEEDS_IMPROVEMENT(2);
	
	private int rating;
	
	private FeedbackRating(int rating)
	{
		this.rating = rating;
	}
	
	public int getValue()
	{
		return rating;
	}
}
