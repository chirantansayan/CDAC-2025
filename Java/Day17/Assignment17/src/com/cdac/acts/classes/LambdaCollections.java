package com.cdac.acts.classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class LambdaCollections
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		List<String> list = new ArrayList<>();
		String name;
		
		System.out.println("Enter 5 Names :-");
		name = scan.nextLine();
		list.add(name);
		name = scan.nextLine();
		list.add(name);
		name = scan.nextLine();
		list.add(name);
		name = scan.nextLine();
		list.add(name);
		name = scan.nextLine();
		list.add(name);
		
		System.out.println("The Names list is :-");
		list.forEach(str ->
		{
			System.out.println(str);
		});
		
		Function<List<String>, String> listFunc = (inplist) ->
		{
			String temp = "";
			for(String str: inplist)
			{
				temp = str + " " + temp;
			}
			return temp;
		};
		System.out.println("Concatenated string is = " + listFunc.apply(list));
		
		System.out.print("Enter a Name to check in the list: ");
		String input = scan.nextLine();
		BiFunction<List<String>, String, Boolean> listBiFunc = (inplist, inp) ->
		{
			for(String str: inplist)
			{
				if(str.equalsIgnoreCase(inp))
				{
					return true;
				}
			}
			return false;
		};
		System.out.println("Is the Name " + input + " present in list: " + listBiFunc.apply(list, input));
		
		Predicate<List<String>> listPred = (inplist) ->
		{
			if(inplist.size() == 5)
			{
				return true;
			}
			return false;
		};
		System.out.println("Is the size of list 5: " + listPred.test(list));
		scan.close();
	}
}
