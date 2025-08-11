package com.cdac.acts.enums;

public enum BookType 
{
	BIO("Biography"),
	NOVELS("Novels"),
	FIC("Fiction"),
	SCIFI("Science Fiction"),
	THRILL("Psychological Thriller");
	
	String type;
	
	private BookType(String type) 
	{
		this.type = type;
	}
	public String getValue()
	{
		return type;
	}
}
