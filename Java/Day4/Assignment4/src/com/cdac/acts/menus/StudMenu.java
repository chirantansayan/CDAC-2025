package com.cdac.acts.menus;
import java.util.Scanner;
public class StudMenu
{
		private long rollNo;
		private String name;
		private int marks;
		
		// Default ctor
		public StudMenu() 
		{
			this.rollNo = 0;
			this.name = "";
			this.marks = 0;
		}


		/**
		 * @param rollNo
		 * @param name
		 * @param marks
		 */
		public StudMenu(long rollNo, String name, int marks) {
			
			this.rollNo = rollNo;
			this.name = name;
			this.marks = marks;
		}
		public static void Sort(StudMenu[] sarr)
		{
			int i,j;
			StudMenu temp;
			for(i = 0;i<2;i++)
			{
				for(j = i+1;j<2;j++)
				{
					if (sarr[i].marks > sarr[j].marks)
					{
						temp = sarr[i];
						sarr[i] = sarr[j];
						sarr[j] = temp;
					}
				}
			}
			
		}
		@Override
		public String toString() {
			return "StudMenu [rollNo=" + rollNo 
					+ ",\n name=" + name 
					+ ", \nmarks=" + marks 
					+ "]";
		}


		public static void main (String []args)
		{
			Scanner sc = new Scanner(System.in);
			long rollNo;
			String name;
			int marks,ch;
			String choice;
			StudMenu[] sarr = new StudMenu[2];
			do
			{
				System.out.print("---------------------------- Menu --------------------------------"
					+ "\n1.Add student "
					+ "\n2.Print Student by roll "
					+ "\n3.Print sorted details by marks "
					+ "\n4.Exit :"
					+ "\n------------------------------------------------------------------"
			        + "\nEnter your choice: ");
			
			ch = sc.nextInt();
			switch(ch)
			{
				case 1:
					for(int i=0;i<2;i++)
					{
						
						System.out.println("Enter the details of Student: ");
						rollNo = sc.nextLong();
						name = sc.next();
						marks = sc.nextInt();
						sarr[i]= new StudMenu(rollNo,name,marks);
					}
					break;
				case 2:
					System.out.println("Enter roll number to search");
					rollNo = sc.nextLong();
					for(int i = 0;i<2;i++)
					{
						if( sarr[i].rollNo == rollNo)
						{
						System.out.println(sarr[i]);
						}
					}
					break; 
				case 3:
					Sort(sarr);
					for(int i = 0;i<2;i++)
					{
						System.out.println(sarr[i]);
					}
					break;
				case 4:
					System.out.println("Exiting................");
					System.exit(0);
					default:
						System.out.println("Invalid Input!");
			}
			System.out.println("Do you want to continue (y/n)");
			choice = sc.next();
			}while(!choice.equalsIgnoreCase("n"));
			
			sc.close();
		}

		
}

