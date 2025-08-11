package com.cdac.acts.main;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Scanner;

import com.cdac.acts.enummeration.Course;
import com.cdac.acts.student.Student;

public class MainStudent
{
	public static void main (String []args) throws ParseException
	{
		Scanner sc = new Scanner(System.in);
		long rollNo = 0;
		String name = null;
		String dob = null;
		String courseChoice = null;
		Student []student= new Student[2];
		
		System.out.println("Enter two Student's datas :-");
		for(int i = 0;i<2;i++)
		{
			System.out.print("\nEnter Student Rollno: ");
			rollNo = sc.nextLong();
			System.out.print("Enter Student Name: ");
			sc.nextLine();
			name = sc.nextLine();
			System.out.print("Enter Student Date of Birth: ");
			dob = sc.nextLine();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate localDate = LocalDate.parse(dob);
			dob = localDate.format(formatter);
			System.out.print("Enter Student Course: ");
			courseChoice = sc.nextLine();
			
			Student stud = new Student();
			stud.setRollNo(rollNo);
			stud.setName(name);
			stud.setDob(dob);
			stud.setCourse(Course.valueOf(courseChoice));
			student[i] = stud;
		}
		
		System.out.println("\nBefore sorting Students are :-\n" + Arrays.toString(student));
		Student.sortDate(student);
		System.out.println("\nAfter sorting Students are :-\n" + Arrays.toString(student));
		sc.close();
	}
}
