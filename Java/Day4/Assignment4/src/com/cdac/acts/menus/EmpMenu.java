package com.cdac.acts.menus;

import java.util.Scanner;

public class EmpMenu
{
		private long empid;
		private String name;
		private double salary;
		
		public EmpMenu() 
		{
			this.empid = 0;
			this.name = "";
			this.salary = 0;
		}
		public EmpMenu(long empid, String name, double salary)
		{	
			this.empid = empid;
			this.name = name;
			this.salary = salary;
		}
		
		@Override
		public String toString()
		{
			return "Employee is:\nemployee ID = " + empid 
					+ "\nemployee Name = " + name 
					+ "\nemployee Salary = " + salary;
		}
		public static void sortOnSal(EmpMenu[] emp)
		{
			EmpMenu temp;
			for(int i=0; i<2; i++)
			{
				for(int j=i+1; j<2; j++)
				{
					if (emp[i].salary > emp[j].salary)
					{
						temp = emp[i];
						emp[i] = emp[j];
						emp[j] = temp;
					}
				}
			}
		}

		public static void main (String[] args)
		{
			Scanner scan = new Scanner(System.in);
			long empid;
			String name, ch;
			double salary;
			int choice;
			
			EmpMenu[] emp = new EmpMenu[2];
			do
			{
				System.out.print("---------------------------- Menu --------------------------------"
						           + "\n1. Add an Employee"
						           + "\n2. Print Employee by employee ID"
						           + "\n3. Print All employees sorted by Salary"
						           + "\n4. Exit"
						           + "\n-------------------------------------------------------------------"
						           + "\nEnter your choice: ");
				choice = scan.nextInt();
				System.out.println();
				switch(choice)
				{
					case 1:
					{
						for(int i=0; i<2; i++)
						{
							
							System.out.println("Enter the details of Employee:- ");
							empid = scan.nextLong();
							name = scan.next();
							salary = scan.nextDouble();
							emp[i] = new EmpMenu(empid, name, salary);
							System.out.println();
						}
						break;
					}
					case 2:
					{
						System.out.print("Enter employee ID to search: ");
						empid = scan.nextLong();
						for(int i=0; i<2; i++)
						{
							if(emp[i].empid == empid)
							{
								System.out.println(emp[i] + "\n");
							}
						}
						break;
					}
					case 3:
					{
						sortOnSal(emp);
						for(int i=0; i<2; i++)
						{
							System.out.println(emp[i] + "\n");
						}
						break;
					}
					case 4:
					{
						System.out.println("Program Terminated...");
						System.exit(0);
					}
					default:
					{
						System.out.println("Invalid Input!");
					}
				}
				System.out.print("Do you want to continue(y/n): ");
				ch = scan.next();
			}while(!ch.equalsIgnoreCase("n"));	
			scan.close();
		}
}
