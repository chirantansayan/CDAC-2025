package com.cdac.acts.classes.employees;

public class Address 
{
	private String houseNo;
	private String laneNo;
	private String area;
	private String pincode;
	public Address() 
	{
		this.houseNo = "";
		this.laneNo = "";
		this.area = "";
		this.pincode = "";
	}
	public Address(String houseNo, String laneNo, String area, String pincode) 
	{
		this.houseNo = houseNo;
		this.laneNo = laneNo;
		this.area = area;
		this.pincode = pincode;
	}
	public String toString() {
		return houseNo 
				+ ", " + laneNo 
				+ ", " + area 
				+ ", " + pincode;
	}
}
