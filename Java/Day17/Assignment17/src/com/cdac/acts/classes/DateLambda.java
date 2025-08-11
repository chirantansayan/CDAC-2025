package com.cdac.acts.classes;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.function.Function;

public class DateLambda
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter a date in format yyyy-MM-dd: ");
		String strdate = scan.next();
		
		Function<String, LocalDate> localFunc = (str) -> LocalDate.parse(str);
		LocalDate locdate = localFunc.apply(strdate);
		System.out.println(locdate);
		
		Function<LocalDate, String> strFunc = (local) -> local.toString();
		System.out.println(strFunc.apply(locdate));
		scan.close();
	}
}
