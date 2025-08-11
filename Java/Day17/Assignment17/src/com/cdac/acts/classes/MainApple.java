package com.cdac.acts.classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainApple
{	
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		Apple apple = new Apple();
		List<Apple> apples = new ArrayList<>();
		
		char ch;
		do
		{
			System.out.print("Enter apple Weight: ");
			float weight = scan.nextFloat();
			System.out.print("Enter apple Color: ");
			String color = scan.next();
			System.out.print("Enter apple Taste: ");
			String taste = scan.next();
			apple = new Apple(weight, color, taste);
			apples.add(apple);
			
			System.out.print("\nDo you want to continue(y/n): ");
			ch = scan.next().charAt(0);
		}while(ch != 'n');
		
		System.out.println("\nWeight filter > 30 :-");
		apples.stream().filter(iPhone -> iPhone.getWeight() > 30).forEach(System.out::println);
//		apples.stream().filter(iPhone -> iPhone.getWeight() > 30).forEach(x -> System.out.println(x));
		
		System.out.println("\nColor filter for BLACK :-");
		Stream<Apple> something = apples.stream().filter(iPhone -> iPhone.getColor().equalsIgnoreCase("black"));
		List<Apple> appless = something.collect(Collectors.toList());
		appless.forEach(System.out::println);
		
		System.out.println("\nWeight filter > 30 and Color filter for BLACK :-");
		apples.stream().filter(iPhone -> iPhone.getWeight() > 30 
								&& iPhone.getColor().equalsIgnoreCase("black")).forEach(System.out::println);
		
		System.out.println("\nWeight filter > 30 , Color filter for BLACK and taste filter for BITTER :-");
		apples.stream().filter(iPhone -> iPhone.getWeight() > 30 
								&& iPhone.getColor().equalsIgnoreCase("black")
								&& iPhone.getTaste().equalsIgnoreCase("bitter")).forEach(System.out::println);
		
		System.out.println("\nSorted list by Weight :-");
		apples.stream().sorted().forEach(System.out::println);
		
		System.out.println("\nSorted list by Color :-");
		apples.stream().sorted((apple1, apple2) -> apple1.getColor().compareTo(apple2.getColor())).forEach(System.out::println);
//		apples.stream().sorted(Comparator.comparing(Apple::getColor)).forEach(System.out::println);
		
		System.out.println("\nRed apples removed :-");
		apples.stream().filter(iPhone -> !iPhone.getColor().equalsIgnoreCase("red")).forEach(System.out::println);
		
		System.out.println("\nGreen apples removed :-");
		apples.stream().filter(iPhone -> !iPhone.getColor().equalsIgnoreCase("green")).forEach(System.out::println);
		
		System.out.println("\nSet of apples is :-");
		Set<Apple> appleSet = apples.stream().collect(Collectors.toSet());
		appleSet.stream().forEach(System.out::println);
		
		System.out.println("\nSet of apples is without duplicates:-");
		apples.stream().collect(Collectors.toCollection(() -> new TreeSet<>())).forEach(System.out::println);
		scan.close();
	}
}
