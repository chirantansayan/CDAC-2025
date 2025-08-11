package com.cdac.acts.student;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

import com.cdac.acts.enummeration.Course;

public class Student
{
		private long rollNo;
		private String name;
		private String dob;
		private Course course;
		private static final String FORMAT = "dd/MM/yyyy";
		
		public Student() 
		{
			this.rollNo = 0;
			this.name = "";
			this.dob = "0000-00-00";
			this.course = null;
		}
		
		public void setRollNo(long rollNo)
		{
			this.rollNo = rollNo;
		}
		public void setName(String name)
		{
			this.name = name;
		}
		public void setDob(String dob)
		{
			this.dob = dob;
		}
		public void setCourse(Course course)
		{
			this.course = course;
		}

		@Override
		public String toString()
		{
			return "\nStudent RollNo = " + rollNo 
					+ "\nStudent Name = " + name 
					+ "\nStudent DOB = " + dob 
					+ "\nStudent Course = " + course.getvalue() + "\n";
		}
		public static void sortDate(Student[] student) throws ParseException
		{
			Student temp;
			for(int i = 0;i<2;i++)
			{
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat(FORMAT);
				Date date1 = simpleDateFormat.parse(student[i].dob);
				for(int j = i+1;j<2; j++)
				{
					Date date2 = simpleDateFormat.parse(student[j].dob);
					if(date1.after(date2))
					{
						temp = student[i];
						student[i] = student[j];
						student[j] = temp;
					}
				}
			}
		}
}
