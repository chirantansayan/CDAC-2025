package com.cdac.acts.classes.main;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import com.cdac.acts.classes.Printer;
import com.cdac.acts.enums.PrinterType;

public class RunPrinter
{
	public static void writePrinter(Printer print, String file) throws IOException
	{
		try(ObjectOutputStream oos = new ObjectOutputStream(
			new BufferedOutputStream(new FileOutputStream(file))))
		{
			oos.writeObject(print);
		}
	}
	public static Map<String, Printer> readPrinter(String file) throws IOException, ClassNotFoundException
	{
		Printer print = new Printer();
		Map<String, Printer> map = new HashMap<>();
		
		File f = new File(file);
        if (f.length() == 0)
        {
        	System.out.println("The file is empty!");
            return map;
        }
        else
        {
        	try(ObjectInputStream ois = new ObjectInputStream(
        			new BufferedInputStream(new FileInputStream(file))))
        	{
        		while(true)
        		{
        			try
        			{
        				print = (Printer) ois.readObject();
        				map.put(print.getSerialNo(), print);
        			}
        			catch(EOFException e)
        			{
        				break;
        			}
        		}
        	}
        	return map;
        }
	}
	public static void updatePrice(String file, Map<String, Printer> map, Scanner scan) throws IOException, ClassNotFoundException
	{
		System.out.print("\nEnter printer SerialNo to update price: ");
		String serial = scan.nextLine();
		
		Printer print = new Printer();
		try(ObjectInputStream ois = new ObjectInputStream(
				new BufferedInputStream(new FileInputStream(file))))
			{
				while(true)
				{
					try
					{
						print = (Printer) ois.readObject();
						if(print.getSerialNo().equalsIgnoreCase(serial))
						{
							System.out.print("Enter new Price: ");
							double price = scan.nextDouble();
							print.setPrice(price);
							map.put(serial, print);
							break;
						}
					}
					catch(EOFException e)
					{
						break;
					}
				}
			}
		try(ObjectOutputStream oos = new ObjectOutputStream(
			new BufferedOutputStream(new FileOutputStream(file))))
		{
			oos.writeObject(map);
		}
	}
	
	public static void main(String args[]) throws IOException, ClassNotFoundException
	{
		Scanner scan = new Scanner(System.in);
		Printer print = new Printer();
		Map<String, Printer> map = new HashMap<>();
		
		System.out.print("Enter the filename to save printers: ");
		String file = scan.nextLine();
		map = readPrinter(file);
		
		int choice;
		char ch;
		do
		{
			System.out.print("\n----------------------- Menu ----------------------"
								+ "\n1. Add Printer"
								+ "\n2. Update Printer Price"
								+ "\n3. Print All Printers"
								+ "\n-------------------------------------------------"
								+ "\nEnter your choice: ");
			choice = scan.nextInt();
			scan.nextLine();
			
			switch(choice)
			{
			case 1:
			{
				System.out.print("\nEnter printer details :-" + "\nSerial Number: ");
				String serialNo = scan.nextLine();
				System.out.print("Model Number: ");
				String modelNo = scan.nextLine();
				System.out.print("Price: ");
				double price = scan.nextDouble();
				scan.nextLine();
				System.out.print("Type: ");
				String type = scan.nextLine();
				System.out.print("Date of Manufacturing: ");
				String date = scan.next();
				LocalDate dateOfManufacturing = LocalDate.parse(date);
				print = new Printer(serialNo, modelNo, price, PrinterType.valueOf(type), dateOfManufacturing);
				writePrinter(print, file);
				map = readPrinter(file);
				break;
			}
			case 2:
			{
				updatePrice(file, map, scan);
				break;
			}
			case 3:
			{
				for(Map.Entry<String, Printer> m: map.entrySet())
				{
					System.out.print(m.getKey() + " ");
					System.out.println(m.getValue());
				}
				break;
			}
			default:
			{
				System.out.println("\nWrong choice entered!");
			}
			}
			
			System.out.print("\nDo you want to continue(y/n): ");
			ch = scan.next().charAt(0);
		}while(ch != 'n');
		scan.close();
	}
}
