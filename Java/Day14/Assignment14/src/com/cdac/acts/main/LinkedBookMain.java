package com.cdac.acts.main;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

import com.cdac.acts.classes.BookDetails;
import com.cdac.acts.enums.BookType;
import com.cdac.acts.validations.BookNotFound;
import com.cdac.acts.validations.BookQuantityExceeded;
import com.cdac.acts.validations.DuplicateBookEntry;

public class LinkedBookMain 
{
	public void add(Scanner scan,Map<String,BookDetails> books)
	{
		BookDetails book = new BookDetails();
		String title;
		String bookType;
		double price;
		String publishedDate;
		String authorName;
		int quantity;
		
		System.out.println("\nEnter Title of Book: ");
		title = scan.nextLine();
		book = books.get(title);
		if(book == null)
		{
			System.out.println("Enter Type of Book BIO,NOVEL,FIC,SCIFI,THRILL: ");
			bookType = scan.nextLine();
			System.out.println("Enter Price of Book: ");
			price = scan.nextDouble();
			scan.nextLine();
			System.out.println("Enter publishedDate ");
			publishedDate = scan.next();
			scan.nextLine();
			System.out.println("Enter Author Name of Book: ");
			authorName = scan.nextLine();
			System.out.println("Enter Quantity of Book: ");
			quantity = scan.nextInt();
			scan.nextLine();
			
			book = new BookDetails(title,BookType.valueOf(bookType),price, LocalDate.parse(publishedDate),authorName,quantity);
			books.put(book.getTitle(),book);
		}
		else
		{
			throw new DuplicateBookEntry("Error: Book is already present!");
		}
	}
	public void display(Map<String, BookDetails> books)
	{
		System.out.println(books);
	}
	public void allot(Scanner scan, Map<String, BookDetails> books)
	{
		System.out.println("\nEnter book title to borrow: ");
		String userTitle = scan.nextLine();
		BookDetails book = new BookDetails();
		book = books.get(userTitle);
		if(book != null)
		{
			if(book.getQuantity() != 0)
			{
				book.setQuantity(book.getQuantity() - 1);
				System.out.println("Book alloted to you successfully, please enjoy.");
			}
			else
			{
				throw new BookQuantityExceeded("Error: Sorry, this book is not available!");
			}
		}
		else
		{
			throw new BookNotFound("Error: Sorry, we don't have this book!");
		}
	}
	public void bookReturn(Scanner scan, Map<String, BookDetails> books)
	{
		System.out.println("\nEnter book title to return: ");
		String userTitle = scan.nextLine();
		BookDetails book = new BookDetails();
		book = books.get(userTitle);
		if(book != null)
		{
			if(book.getQuantity() != book.getOgQuantity())
			{
				book.setQuantity(book.getQuantity() + 1);
				System.out.println("Thank you for returning the book on time.");
			}
			else
			{
				throw new BookQuantityExceeded("Error: All copies of this book are already returned!");
			}
		}
		else
		{
			throw new BookNotFound("Error: This is not our book!");
		}
	}
	public void remove(Scanner scan, Map<String, BookDetails> books)
	{
		System.out.println("\nEnter book title to remove: ");
		String userTitle = scan.nextLine();
		BookDetails book = books.get(userTitle);
		if(book != null)
		{
			books.remove(userTitle);
			System.out.println("Book is removed successfully.");
		}
		else
		{
			throw new BookNotFound("Error: No such book present!");
		}
	}
	
	public static void main(String[] args)
	{
		try (Scanner scan = new Scanner(System.in))
		{
			String choice;
			
			Map<String,BookDetails> books = new LinkedHashMap<>();
			HashBookMain bookm = new HashBookMain();
			
			do {
				
				int ch;
				System.out.println("1 Add book.\r\n"
						+ "2 Display All books\r\n"
						+ "3 Allot book to student (quantity -1). Find by book title\r\n"
						+ "4 Take book return (quantity +1) Find by book title\r\n"
						+ "5 Remove book\r\n"
						+ "Enter your choice: ");
				ch = scan.nextInt();
				scan.nextLine();
				switch(ch) 
				{
				case 1:
					try
					{
						bookm.add(scan,books);
					}
					catch(DuplicateBookEntry d)
					{
						d.printStackTrace();
					}
					break;
				case 2:
					System.out.println();
					bookm.display(books);
					break;
				case 3:
					try
					{
						bookm.allot(scan, books);
					}
					catch(BookNotFound e)
					{
						e.printStackTrace();
					}
					catch(BookQuantityExceeded q)
					{
						q.printStackTrace();
					}
					break;
				case 4:
					try
					{
						bookm.bookReturn(scan ,books);
					}
					catch(BookNotFound e)
					{
						e.printStackTrace();
					}
					catch(BookQuantityExceeded q)
					{
						q.printStackTrace();
					}
					break;
				case 5:
					try
					{
						bookm.remove(scan, books);
					}
					catch(BookNotFound e)
					{
						e.printStackTrace();
					}
					break;
				default:
					System.out.println("\nINVALID INPUT!");
				}
				System.out.println("\nDo you want to continue(Y/N) ");
				choice = scan.nextLine();
				}while(!choice.equalsIgnoreCase("N"));
		}
	}
}
