package com.cdac.acts.classes;

import java.time.LocalDate;

import com.cdac.acts.enums.BookType;

public class BookDetails 
{
	private String title;
	private BookType bookType;
	private double price;
	private LocalDate publishedDate;
	private String authorName;
	private int quantity;
	private int ogQuantity;
	
	public BookDetails() 
	{
	}
	public BookDetails(String title,BookType bookType, double price, LocalDate publishedDate,String authorName,int quantity)
	{
		this.title = title;
		this.bookType = bookType;
		this.price = price;
		this.publishedDate = publishedDate;
		this.authorName = authorName;
		this.quantity = quantity;
		this.ogQuantity = this.quantity;
	}
	public String getTitle() {
		return title;
	}
	public BookType getBookType() {
		return bookType;
	}
	public double getPrice() {
		return price;
	}
	public LocalDate getPublishedDate() {
		return publishedDate;
	}
	public String getAuthorName() {
		return authorName;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public int getOgQuantity() {
		return ogQuantity;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setBookType(BookType bookType) {
		this.bookType = bookType;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setPublishedDate(LocalDate publishedDate) {
		this.publishedDate = publishedDate;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() 
	{
		return  "\nBook Type: " + bookType.getValue() 
				+ "\nPrice: " + price 
				+ "\nPublished Date: "+ publishedDate 
				+ "\nAuthor Name: "+ authorName 
				+ "\nQuantity: " + quantity;
	}		
}
