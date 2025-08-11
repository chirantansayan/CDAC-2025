package com.cdac.acts.QueueList;

public class QueueSLLMain {
	public static void testSList() {
		Queue l1 = new SinglyLLQueue();
		
		l1.addAtRear(20);
		l1.addAtRear(30);
		l1.addAtRear(40);
		l1.print();
		
		l1.deleteFirstNode();
		l1.print();
		l1.deleteFirstNode();
		l1.print();
	}
	public static void main(String[] args) {
		testSList();
	}

}

