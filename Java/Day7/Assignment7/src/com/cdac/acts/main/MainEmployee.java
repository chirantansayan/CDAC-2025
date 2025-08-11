package com.cdac.acts.main;

import java.util.Scanner;

import com.cdac.acts.employee.Employee;
import com.cdac.acts.enummeration.Dept;

public class MainEmployee
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter Employee details below :-" + "\nEmployee ID: ");
		long empid = scan.nextLong();
		System.out.print("Employee Name: ");
		scan.nextLine();
		String name = scan.nextLine();
		System.out.print("Employee Salary: ");
		double salary = scan.nextDouble();
		System.out.print("Employee Date of Birth: ");
		scan.nextLine();
		String dob = scan.nextLine();
		System.out.print("Employee Date of Joining: ");
		String doj = scan.nextLine();
		System.out.print("Employee Department: ");
		String department = scan.nextLine();
		
		Employee employee = new Employee(empid, name, salary, dob, doj, Dept.valueOf(department));
		employee.gratuity();
		System.out.println(employee);
		scan.close();
	}
}
