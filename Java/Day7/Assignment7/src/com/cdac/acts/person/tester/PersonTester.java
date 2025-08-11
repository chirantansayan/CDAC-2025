package com.cdac.acts.person.tester;

import com.cdac.acts.person.Address;
import com.cdac.acts.person.Person;

public class PersonTester 
{
	public static void main(String[] args) 
	{
		Address address = new Address("201","112","London","10000");
		Person person = new Person("12345678","Ashwini","1997-05-06",address);
	    Person.CalcAge(person);
	    Person.bornBefore(person);
	}
}
