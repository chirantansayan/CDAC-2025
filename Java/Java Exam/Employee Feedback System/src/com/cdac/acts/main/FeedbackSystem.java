package com.cdac.acts.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.cdac.acts.enums.FeedbackRating;
import com.cdac.acts.exceptions.InvalidDateException;
import com.cdac.acts.pojos.EmployeeFeedback;

public class FeedbackSystem
{
	public static void main(String args[])
	{	
		List<EmployeeFeedback> feedbackList = new ArrayList<>();
		EmployeeFeedback employeeFeedback = new EmployeeFeedback();
		
		try(Scanner scan = new Scanner(System.in))
		{
			char ch;
			int choice;
			do
			{
				System.out.print("------------------------- Menu --------------------------"
									+ "\n1. Add a new Feedback entry"
									+ "\n2. Display all Feedback for a specific employee"
									+ "\n3. Display Feedback with a specific rating"
									+ "\n4. Display average Feedback rating for an employee"
									+ "\n5. Display all feedback sorted by date"
									+ "\n---------------------------------------------------------"
									+ "\nEnter your choice: ");
				choice = scan.nextInt();
				scan.nextLine();
				
				switch(choice)
				{
				case 1:
				{
					System.out.print("\nEnter Employee Name: ");
					String name = scan.nextLine();
					System.out.print("Enter Feedback Text: ");
					String feedback = scan.nextLine();
					System.out.println("Enter Feedback Rating only out of the below :-"
										+ "\nOutstanding,"
										+ "\nVery_Good,"
										+ "\nGood"
										+ "\nNeeds_Improvement");
					String rating = scan.nextLine();
					System.out.print("Enter Feedback Date only in yyyy-MM-dd format: ");
					String date = scan.next();
					LocalDate ldate = LocalDate.parse(date);
					try
					{
						if(ldate.isAfter(LocalDate.now()))
						{
							throw new InvalidDateException();
						}
						else
						{
							employeeFeedback = new EmployeeFeedback(name, feedback, FeedbackRating.valueOf(rating.toUpperCase()), ldate);
							feedbackList.add(employeeFeedback);
						}
					}
					catch(InvalidDateException d)
					{
						d.printStackTrace();
					}
					break;
				}
				case 2:
				{
					System.out.print("Enter employee name to check Feedback: ");
					String name = scan.nextLine();
					System.out.println("All Feedbacks for employee " + name + " are :-");
					List<EmployeeFeedback> list = feedbackList.stream().filter(
							employee -> employee.getEmployeeName().equalsIgnoreCase(name)).collect(Collectors.toList());
					for(EmployeeFeedback employee: list)
					{
						System.out.println(employee.getFeedbackText());
					}
					break;
				}
				case 3:
				{
					System.out.print("Enter rating to check those employees: ");
					String rating = scan.nextLine();
					System.out.println("All employees with Feedback based on " + rating + " rating are :-");
					feedbackList.stream().filter(
							employee -> employee.getRating().getValue() == 
							FeedbackRating.valueOf(rating.toUpperCase()).getValue()).forEach(System.out::println);
					break;
				}
				case 4:
				{
					int sum = 0, ctr = 0;
					float averageRating;
					System.out.print("Enter employee name to calculate average Feedback ratings: ");
					String name = scan.nextLine();
					System.out.println("Average Feedback rating of employee " + name + " is :-");
					List<EmployeeFeedback> list = feedbackList.stream().filter(
							employee -> employee.getEmployeeName().equalsIgnoreCase(name)).collect(Collectors.toList());
					for(EmployeeFeedback employee: list)
					{
						ctr++;
						sum = sum + employee.getRating().getValue();
					}
					averageRating = sum/ctr;
					System.out.println(averageRating);
					break;
				}
				case 5:
				{
					System.out.println("All feedback entries sorted by date are :-");
					feedbackList.stream().sorted().forEach(System.out::println);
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
		}
	}
}
