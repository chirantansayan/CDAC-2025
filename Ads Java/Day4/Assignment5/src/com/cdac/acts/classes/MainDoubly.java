package com.cdac.acts.classes;

import com.cdac.acts.interfaces.DList;

public class MainDoubly {
	public static void testDoublyList() {
		DList l1 = new DoublyList();

		l1.addAtFront(5);
		l1.addAtFront(6);

		l1.addAtFront(11);
		l1.addAtFront(10);

		l1.print();
		l1.printBackward();

		l1.addAtRear(20);
		l1.print();
		try {
			System.out.println("Deleted Element: " + l1.deleteFirstNode());
		} catch (Exception e) {
			e.printStackTrace();
		}
		l1.print();
		l1.addAtRear(3000);
		l1.print();
	}

	public static void main(String[] args) {
		testDoublyList();
	}
}
