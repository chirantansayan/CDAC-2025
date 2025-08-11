package com.cdac.acts.person;

public class Address 
{
	private String HouseNo;
	private String LaneNo;
	private String area;
	private String pincode;
	
	public Address() 
	{
		this.HouseNo = "";
		this.LaneNo = "";
		this.area = "";
		this.pincode = "";
	}
	public Address(String houseNo, String laneNo, String area, String pincode) 
	{
		HouseNo = houseNo;
		LaneNo = laneNo;
		this.area = area;
		this.pincode = pincode;
	}
	
	@Override
	public String toString()
	{
		return "Address "
				+ "\nHouseNo=" + HouseNo 
				+ "\n LaneNo=" + LaneNo 
				+ "\n area=" + area 
				+ "\n pincode=" + pincode ;
	}
}
