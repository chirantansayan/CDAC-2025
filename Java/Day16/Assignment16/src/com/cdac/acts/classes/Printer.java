package com.cdac.acts.classes;

import java.io.Serializable;
import java.time.LocalDate;

import com.cdac.acts.enums.PrinterType;

public class Printer implements Serializable 
{
	private static final long serialVersionUID = -6818671351381730768L;
	private String serialNo;
	private String modelNo;
	private double price;
	private PrinterType type;
	private LocalDate dateOfManufacturing;
	public Printer() {
		super();
	}
	public Printer(String serialNo, String modelNo, double price, PrinterType type, LocalDate dateOfManufacturing) {
		super();
		this.serialNo = serialNo;
		this.modelNo = modelNo;
		this.price = price;
		this.type = type;
		this.dateOfManufacturing = dateOfManufacturing;
	}
	@Override
	public String toString() {
		return "Printer [serialNo=" + serialNo + ", modelNo=" + modelNo + ", price=" + price + ", type=" + type
				+ ", dateOfManufacturing=" + dateOfManufacturing + "]";
	}
	public String getSerialNo() {
		return serialNo;
	}
	public void setPrice(double price) {
		this.price = price;
	}
}
