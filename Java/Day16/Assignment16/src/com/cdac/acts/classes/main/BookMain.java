package com.cdac.acts.classes.main;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cdac.acts.classes.BookDetails;
import com.cdac.acts.enums.BookType;

public class BookMain 

{
	public static void saveBook(BookDetails book, String fileName) throws IOException
	{
		try (DataOutputStream dos = new DataOutputStream(
				new BufferedOutputStream(new FileOutputStream(fileName))))    //Book object data write 
		{
			dos.writeUTF(book.getTitle());
			dos.writeUTF(book.getBookType().toString());
			dos.writeUTF(book.getAuthorName());
			dos.write(book.getQuantity());
			dos.writeUTF(book.getPublishedDate().toString());
			dos.writeDouble(book.getPrice());
			dos.flush();
		} 
	}
	public static void readBook(String fileName) throws IOException
	{
		try(DataInputStream dis = new DataInputStream(
				new BufferedInputStream(new FileInputStream(fileName))))	//Book object data read 
		{
			String title = dis.readUTF();
			BookType bookType = BookType.valueOf(dis.readUTF());
			String authName = dis.readUTF();
			int quantity = dis.read();
			LocalDate pubDate = LocalDate.parse(dis.readUTF());
			double price = dis.readDouble();

			System.out.println("\nBook details are :-" + "\nTitle = " + title
					+ "\nType = " + bookType.getValue()
					+ "\nAuthor Name = " + authName
					+ "\nQuantity = " + quantity
					+ "\nPublished Date = " + pubDate
					+ "\nPrice = ₹" + price);
		}
	}
	public static void saveBooks(List<BookDetails> books, String lfileName) throws IOException
	{
		try (DataOutputStream dos = new DataOutputStream(
				new BufferedOutputStream(new FileOutputStream(lfileName)))) 	//Multiple Book object list data write
		{
			for(BookDetails book: books)
			{
				dos.writeUTF(book.getTitle());
				dos.writeUTF(book.getBookType().toString());
				dos.writeUTF(book.getAuthorName());
				dos.write(book.getQuantity());
				dos.writeUTF(book.getPublishedDate().toString());
				dos.writeDouble(book.getPrice());
			}
			dos.flush();
		} 
	}
	public static void readBooks(String fileName) throws IOException
	{
		try(DataInputStream dis = new DataInputStream(
				new BufferedInputStream(new FileInputStream(fileName))))  // Multiple  Book object data read
		{
			while(dis.available() > 0)
			{
				String title = dis.readUTF();
				BookType bookType = BookType.valueOf(dis.readUTF());
				String authName = dis.readUTF();
				int quantity = dis.read();
				LocalDate pubDate = LocalDate.parse(dis.readUTF());
				double price = dis.readDouble();

				System.out.println("\nBook details are :-" + "\nTitle = " + title
						+ "\nType = " + bookType.getValue()
						+ "\nAuthor Name = " + authName
						+ "\nQuantity = " + quantity
						+ "\nPublished Date = " + pubDate
						+ "\nPrice = ₹" + price);
			}
		}
	}

	public static void main(String...args) throws IOException
	{
		try(Scanner scan = new Scanner(System.in))
		{
			System.out.println("Enter File Name : ");
			String fileName = scan.nextLine();
			List<BookDetails> books = new ArrayList<>();
			
			System.out.print("\nEnter book details :-" + "\nTitle: ");
			String title = scan.nextLine();
			System.out.print("Type: ");
			String type = scan.nextLine();
			System.out.print("Author Name: ");
			String authName = scan.nextLine();
			System.out.print("Quantity: ");
			int quantity = scan.nextInt();
			System.out.print("Published Date: ");
			String date = scan.next();
			LocalDate pubDate = LocalDate.parse(date);
			System.out.print("Price: ");
			double price = scan.nextDouble();
			scan.nextLine();
			BookDetails book = new BookDetails(title, BookType.valueOf(type), price, pubDate, authName, quantity);

			saveBook(book, fileName);
			readBook(fileName);

			System.out.println("\nEnter File Name : ");
			String lfileName = scan.nextLine();
			char ch;
			do
			{
				System.out.print("\nEnter book details :-" + "\nTitle: ");
				String ltitle = scan.nextLine();
				System.out.print("Type: ");
				String ltype = scan.nextLine();
				System.out.print("Author Name: ");
				String lauthName = scan.nextLine();
				System.out.print("Quantity: ");
				int lquantity = scan.nextInt();
				System.out.print("Published Date: ");
				String ldate = scan.next();
				LocalDate lpubDate = LocalDate.parse(ldate);
				System.out.print("Price: ");
				double lprice = scan.nextDouble();
				BookDetails lbook = new BookDetails(ltitle, BookType.valueOf(ltype), lprice, lpubDate, lauthName, lquantity);
				books.add(lbook);										//add book details to list
				System.out.println("\nDo you want to continue (y/n)");
				ch = scan.next().charAt(0);
				scan.nextLine();
			}while(ch != 'n');
			saveBooks(books, lfileName);               	//save multiple book data to list
			readBooks(lfileName);						//reading multiple book data from file
		}
	}
}
