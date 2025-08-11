package com.cdac.acts.sorted;

public class SortedSinglyMain {
	public static void testSList() {
		SortedList l1 = new SortedSinglyList();
		
		l1.insert(20);
		l1.insert(30);
		l1.insert(50);
		l1.insert(30);
		l1.insert(40);
		l1.insert(30);
		l1.insert(60);
		l1.print();
		
		l1.delete(30);
		l1.print();
		l1.delete(40);
		l1.print();
		System.out.println("Is 30 present? = " + l1.search(30));
		System.out.println("Is 40 present? = " + l1.search(40));
		System.out.println("Is 50 present? = " + l1.search(50));
		
		l1.deleteAll(30);
		l1.print();
		
		l1.insert(20);
		l1.insert(20);
		l1.print();
		
		l1.deleteAll(20);
		l1.print();
	}
	public static void main(String[] args) {
		testSList();
	}
}
