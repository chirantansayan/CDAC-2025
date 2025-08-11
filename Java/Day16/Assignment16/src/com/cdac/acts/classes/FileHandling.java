package com.cdac.acts.classes;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class FileHandling
{
	public static void main(String args[]) throws FileNotFoundException, IOException
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Please enter a file or directory name: ");
		String input = scan.nextLine();
		File file = new File(input);
		String text = "";
				
		if(file.isDirectory())
		{
			String[] names = file.list();
			System.out.println(Arrays.toString(names));
		}
		else if(!file.exists())
		{
			file.createNewFile();
			System.out.println("There was no file, so created NEW!");
		}
		
		BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
		while((text = bufferedReader.readLine()) != null)
		{
			System.out.println(text);
		}
		bufferedReader.close();
		
		System.out.println("Enter Which File to transfer to :");
		input = scan.nextLine();
		BufferedWriter written = new BufferedWriter(new FileWriter(input));
		bufferedReader = new BufferedReader(new FileReader(file));
		while((text = bufferedReader.readLine()) != null)
		{
			written.write(text);
		}
		written.close();
		bufferedReader.close();
		
		bufferedReader = new BufferedReader(new FileReader(input));
		while((text = bufferedReader.readLine()) != null)
		{
			System.out.println(text);
		}
		bufferedReader.close();
		scan.close();
	}
}
