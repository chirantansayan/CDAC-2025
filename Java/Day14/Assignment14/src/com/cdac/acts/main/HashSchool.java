package com.cdac.acts.main;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import com.cdac.acts.classes.Student;
import com.cdac.acts.classes.StudentKey;

public class HashSchool
{	
	public static void main(String args[])
	{
		Student student = new Student();
		StudentKey key = new StudentKey();
		Map<StudentKey, Student> students = new HashMap<>();
		String name, division, standard;
		int rollNo, choice;
		char ch;
		
		try (Scanner scan = new Scanner(System.in))
		{	
			do
			{
				System.out.println("\n1. Add Student"
						+ "\n2. Find Student"
						+ "\n3. Display all Students"
						+ "\nEnter your choice: ");
				choice = scan.nextInt();
				scan.nextLine();
				
				switch(choice) 
				{
				case 1:
				{
					System.out.println("RollNo: ");
					rollNo = scan.nextInt();
					scan.nextLine();
					System.out.println("Name: ");
					name = scan.nextLine();
					System.out.println("Standard: ");
					standard = scan.nextLine();
					System.out.println("Division: ");
					division = scan.nextLine();
					
					student = new Student(rollNo, name, division, standard);
					key = new StudentKey(rollNo, division, standard);
					students.put(key, student);
					break;
				}
				case 2:
				{
					System.out.println("Standard: ");
					standard = scan.nextLine();
					System.out.println("Division: ");
					division = scan.nextLine();
					System.out.println("RollNo: ");
					rollNo = scan.nextInt();
					
					key = new StudentKey(rollNo, division, standard);
					Set<Map.Entry<StudentKey, Student>> entries = students.entrySet();
					for(Map.Entry<StudentKey, Student> entry: entries)
					{
						if(entry.getKey().equals(key))
						{
							System.out.println(entry.getValue());
						}
					}
					break;
				}
				case 3:
				{
					System.out.println(students.values());
					break;
				}
				default:
				{
					System.out.println("\nINVALID INPUT!");
				}
				}
				System.out.println("\nDo you want to continue(Y/N) ");
				ch = scan.next().charAt(0);
				}while(ch != 'n');
		}
	}
}
