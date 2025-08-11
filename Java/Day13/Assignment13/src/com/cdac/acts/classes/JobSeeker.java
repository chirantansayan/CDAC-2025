package com.cdac.acts.classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.cdac.acts.classes.comparators.DobComparator;
import com.cdac.acts.classes.comparators.GradComparator;
import com.cdac.acts.classes.exceptions.AadharIdException;
import com.cdac.acts.classes.exceptions.DateOfBirthException;
import com.cdac.acts.classes.exceptions.GraduationDateException;
import com.cdac.acts.classes.exceptions.PhoneNumberException;
import com.cdac.acts.enums.Degrees;

public class JobSeeker implements Comparable<JobSeeker>
{
	private String registrationId;
	private String name;
	private String email;
	@SuppressWarnings("unused")
	private String password;
	private LocalDate dateOfBirth;
	private long aadharId;
	private long phoneNumber;
	private LocalDate graduationDate;
	private Degrees degree;
	private Set<JobSeeker> jobs = new HashSet<>();
	
	@Override
	public int compareTo(JobSeeker obj)
	{
		return this.email.compareTo(obj.email);
	}
	public LocalDate getDob()
	{
		return this.dateOfBirth;
	}
	public LocalDate getGrad()
	{
		return this.graduationDate;
	}
	
	public void addSeeker(String registrationId, String name, String email, String password,
							LocalDate dateOfBirth, long aadharId, long phoneNumber,
							LocalDate graduationDate, Degrees degree)
	{
		LocalDate curDate = LocalDate.now();
		try
		{
			if(dateOfBirth.isAfter(curDate))
			{
				throw new DateOfBirthException("Error: Date of Birth cannot be of Future!");
			}
			if(graduationDate.isAfter(curDate) || graduationDate.isBefore(dateOfBirth))
			{
				throw new GraduationDateException("Error: Graduation Date cannot be before Birth or of Future!");
			}
			if(phoneNumber <= 999999999 || phoneNumber > 9999999999l)
			{
				throw new PhoneNumberException("Error: Phone Number is not 10 Digit!");
			}
			if(aadharId <= 99999999999l || aadharId > 999999999999l)
			{
				throw new AadharIdException("Error: Aadhar ID is not 12 Digit!");
			}
			
			JobSeeker job = new JobSeeker();
			job.registrationId = registrationId;
			job.name = name;
			job.email = email;
			job.password = password;
			job.dateOfBirth = dateOfBirth;
			job.aadharId = aadharId;
			job.phoneNumber = phoneNumber;
			job.graduationDate = graduationDate;
			job.degree = degree;
			jobs.add(job);
		}
		catch(DateOfBirthException dob)
		{
			dob.printStackTrace();
		}
		catch(GraduationDateException god)
		{
			god.printStackTrace();
		}
		catch(PhoneNumberException phum)
		{
			phum.printStackTrace();
		}
		catch(AadharIdException aie)
		{
			aie.printStackTrace();
		}
	}
	public void updateEmail(String oldMail, String newMail)
	{
		Iterator<JobSeeker> itr = jobs.iterator();
		while(itr.hasNext())
		{
			JobSeeker job = itr.next();
			if(job.email.equals(oldMail))
			{
				job.email = newMail;
				break;
			}
		}
	}
	public void displayByDegree(String degree)
	{
		String temp;
		for(JobSeeker job: jobs)
		{
			if(job.degree.getValue().equals(degree))
			{
				temp = String.valueOf(job.aadharId);
				System.out.println("\nJob Seeker details are:-"
								+ "\nRegistration ID = " + job.registrationId
								+ "\nName = " + job.name
								+ "\nEmail = " + job.email
								+ "\nDate of Birth = " + job.dateOfBirth.toString()
								+ "\nAadhar ID = " + "**** **** " + temp.substring(8, 12)
								+ "\nPhone Number = " + job.phoneNumber
								+ "\nGraduation Date = " + job.graduationDate.toString()
								+ "\nDegree = " + job.degree.getValue());
			}
		}
	}
	public void sortByMail()
	{
		List<JobSeeker> list = new ArrayList<>(jobs);
		Collections.sort(list);
		jobs = Set.copyOf(list);
		printAll();
	}
	public void sortByDob()
	{
		List<JobSeeker> list = new ArrayList<>(jobs);
		Collections.sort(list, new DobComparator());
		jobs = Set.copyOf(list);
		printAll();
	}
	public void sortByGrad()
	{
		List<JobSeeker> list = new ArrayList<>(jobs);
		Collections.sort(list, new GradComparator());
		jobs = Set.copyOf(list);
		printAll();
	}
	public void printAll()
	{
		String temp;
		for(JobSeeker job: jobs)
		{
			temp = String.valueOf(job.aadharId);
			System.out.println("\nJob Seeker details are:-"
							+ "\nRegistration ID = " + job.registrationId
							+ "\nName = " + job.name
							+ "\nEmail = " + job.email
							+ "\nDate of Birth = " + job.dateOfBirth.toString()
							+ "\nAadhar ID = " + "**** **** " + temp.substring(8, 12)
							+ "\nPhone Number = " + job.phoneNumber
							+ "\nGraduation Date = " + job.graduationDate.toString()
							+ "\nDegree = " + job.degree.getValue());
		}
	}
}
