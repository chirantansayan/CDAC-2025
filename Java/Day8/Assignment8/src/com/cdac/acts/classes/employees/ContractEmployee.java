package com.cdac.acts.classes.employees;

public class ContractEmployee extends Employee
{
	private int duration;
	private double amount;

	public ContractEmployee()
	{
		this.duration = 0;
		this.amount = 0;						
	}
	public ContractEmployee(int empid, String name,int duration ,String houseNo, String laneNo, String area, String pincode) 
	{
		this.empid = empid;
		this.name = name;
		this.duration = duration;
		this.address = new Address(houseNo,laneNo,area,pincode);
	}
	@Override
	public void calcSal(float rate) 
	{
		this.amount = this.duration * rate;
	}
	@Override
	public String toString() {
		return "\nContract Employee ID = " + empid 
				+ "\nContract Employee Name = " + name 
				+ "\nContract Employee Amount = " + amount
				+ " for duration of " + duration + " Years"
				+ "\nContract Employee Address = " + address;
	}
}