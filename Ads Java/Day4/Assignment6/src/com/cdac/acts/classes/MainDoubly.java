package com.cdac.acts.classes;

import com.cdac.acts.interfaces.SortedList;

public class MainDoubly {
	public static void testDoublyList() {
		SortedList l1 = new SortedDList();

		l1.insert(10);
		l1.insert(5);

		l1.insert(10);
		l1.insert(5);
		l1.insert(90);
		l1.insert(80);
		l1.insert(3000);
		l1.print();

		l1.delete(80);
		l1.print();
		l1.deleteAll(10);
		l1.print();
		System.out.println("Is 3000 present : " + l1.search(3000));

	}

	public static void main(String[] args) {
		testDoublyList();
	}
}
