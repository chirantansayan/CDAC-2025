package com.cdac.acts.pojos;

import java.time.LocalDate;

import com.cdac.acts.enums.FeedbackRating;

public class EmployeeFeedback implements Comparable<EmployeeFeedback>
{
	private String employeeId;
	private static final String mainId = "250C40D2AC";
	private static int idAutoGen = 10;
	
	private String employeeName;
	private String feedbackText;
	private FeedbackRating rating;
	private LocalDate feedbackDate;
	
	public EmployeeFeedback()
	{
		super();
	}
	public EmployeeFeedback(String employeeName, String feedbackText, FeedbackRating rating,
			LocalDate feedbackDate)
	{
		employeeId = mainId + idAutoGen;
		idAutoGen = idAutoGen + 1;
		this.employeeName = employeeName;
		this.feedbackText = feedbackText;
		this.rating = rating;
		this.feedbackDate = feedbackDate;
	}

	@Override
	public String toString()
	{
		return "EmployeeFeedback [employeeId=" + employeeId + ", employeeName=" + employeeName + ", feedbackText="
				+ feedbackText + ", rating=" + rating + ", feedbackDate=" + feedbackDate + "]";
	}
	@Override
	public int compareTo(EmployeeFeedback employee)
	{
		if(this.feedbackDate.isAfter(employee.feedbackDate))
		{
			return 1;
		}
		else if(this.feedbackDate.equals(employee.feedbackDate))
		{
			return 0;
		}
		else
		{
			return -1;
		}
	}

	public String getEmployeeId()
	{
		return employeeId;
	}
	public String getEmployeeName()
	{
		return employeeName;
	}
	public void setEmployeeName(String employeeName)
	{
		this.employeeName = employeeName;
	}
	public String getFeedbackText()
	{
		return feedbackText;
	}
	public void setFeedbackText(String feedbackText)
	{
		this.feedbackText = feedbackText;
	}
	public FeedbackRating getRating()
	{
		return rating;
	}
	public void setRating(FeedbackRating rating)
	{
		this.rating = rating;
	}
	public LocalDate getFeedbackDate()
	{
		return feedbackDate;
	}
	public void setFeedbackDate(LocalDate feedbackDate)
	{
		this.feedbackDate = feedbackDate;
	}
}
