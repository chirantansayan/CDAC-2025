package com.cdac.acts.classes;

import java.util.Objects;

public class StudentKey
{
	private String standard;
	private String division;
	private int rollNo;
	
	public StudentKey()
	{
		this.setRollNo(0);
		this.setDivision("NULL");
		this.setStandard("NULL");
	}
	public StudentKey(int rollNo, String division, String standard)
	{
		this.setRollNo(rollNo);
		this.setDivision(division);
		this.setStandard(standard);
	}
	
	public int getRollNo()
	{
		return rollNo;
	}
	public void setRollNo(int rollNo)
	{
		this.rollNo = rollNo;
	}
	public String getDivision()
	{
		return division;
	}
	public void setDivision(String division)
	{
		this.division = division;
	}
	public String getStandard()
	{
		return standard;
	}
	public void setStandard(String standard)
	{
		this.standard = standard;
	}
	@Override
	public int hashCode() {
		return Objects.hash(division, rollNo, standard);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentKey other = (StudentKey) obj;
		return Objects.equals(division, other.division) && rollNo == other.rollNo
				&& Objects.equals(standard, other.standard);
	}
	
	
}
