package com.cdac.acts.QueueList;

public class SinglyLLQueue implements Queue {
	private SList head;
	private SList tail;

	public SinglyLLQueue() {
		head = null;
		tail = null;
	}
	@Override
	public void addAtRear(int element) {
		SList newNode = new SList();
		newNode.data = element;
		newNode.next = null;

		if (isEmpty()) {
			head = newNode;
			tail = newNode;
			return;
		}

		tail.next = newNode;
		tail = newNode;
	}

	@Override
	public int deleteFirstNode() {
		if (isEmpty()) {
			return -1;
		}
		SList temp = head;
		head = head.next;

		if (isEmpty()) {
			tail = head;
		}

		return temp.data;
	}

	@Override
	public boolean isEmpty() {
		if (head == null) {
			return true;
		}

		return false;
	}

	@Override
	public void print() {
		SList current = head;

		while (current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println("");
	}
}
