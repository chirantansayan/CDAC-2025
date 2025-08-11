package com.cdac.acts.classes.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.cdac.acts.classes.JobSeeker;
import com.cdac.acts.enums.Degrees;

public class JobPortal
{
	public static void main(String args[])
	{
		try (Scanner sc = new Scanner(System.in))
		{
			JobSeeker job = new JobSeeker();
			job.addSeeker("124", "Rajesh", "Rajesh@gmail.com", "Raj@123",
						LocalDate.parse("1997-05-12"),124536987458L, 1112223334L,
						LocalDate.parse("2008-04-12"),Degrees.CSE);
			job.addSeeker("125", "Brajesh", "Brajesh@gmail.com", "Braj@123",
					LocalDate.parse("1996-05-12"),124536987233L, 1112223378L,
					LocalDate.parse("2009-04-12"),Degrees.CSE);
			job.addSeeker("126", "Gajesh", "Gajesh@gmail.com", "Gaj@123",
					LocalDate.parse("1995-05-12"),124536984534L, 1112223300L,
					LocalDate.parse("2010-04-12"),Degrees.CSE);
			
			char ch;
			int choice;
			do
			{
				System.out.print("--------------------------- Menu -------------------------"
								+ "\n1. Job Seeker Registration" 
								+ "\n2. Update Email" 
								+ "\n3. Display Job Seeker by Degree"
								+ "\n4. Sort Job Seeker by Email" 
								+ "\n5. Sort Job Seeker by Date of Birth" 
								+ "\n6. Sort Job Seeker by Graduation Date"
								+ "\n----------------------------------------------------------"
								+ "\nEnter your choice: ");
				choice = sc.nextInt();
				sc.nextLine();

				switch(choice)
				{
				case 1:
				{
					System.out.print("\nEnter Job Seeker details :-" + "\nRegistration ID: ");
					String reg = sc.nextLine();
					System.out.print("Name: ");
					String name = sc.nextLine();
					System.out.print("Email: ");
					String mail = sc.nextLine();
					System.out.print("Password: ");
					String password = sc.nextLine();
					System.out.print("Date of Birth: ");
					String dob = sc.next();
					LocalDate birthDate = LocalDate.parse(dob);
					System.out.print("Aadhar ID: ");
					long aadhar = sc.nextLong();
					System.out.print("Phone Number: ");
					long phone = sc.nextLong();
					System.out.print("Graduation Date: ");
					String grad = sc.next();
					LocalDate gradDate = LocalDate.parse(grad);
					System.out.print("Degree: ");
					String degree = sc.next();
					job.addSeeker(reg, name, mail, password, birthDate, aadhar, phone, gradDate, Degrees.valueOf(degree));
					break;
				}
				case 2:
				{
					System.out.print("Enter the email ID to change: ");
					String oldMail = sc.nextLine();
					System.out.print("Enter the new email ID: ");
					String newMail = sc.nextLine();
					job.updateEmail(oldMail, newMail);
					break;
				}
				case 3:
				{
					System.out.print("Enter the degree to display Details: ");
					String degree = sc.nextLine();
					job.displayByDegree(degree);
					break;
				}
				case 4:
				{
					job.sortByMail();
					break;
				}
				case 5:
				{
					job.sortByDob();
					break;
				}
				case 6:
				{
					job.sortByGrad();
					break;
				}
				default :
				{
					System.out.println("Wrong choice!");
				}
				}
				
				System.out.print("\nDo you want to continue(y/n): ");
				ch = sc.next().charAt(0);
			} while (ch != 'n');
		}
	}
}
