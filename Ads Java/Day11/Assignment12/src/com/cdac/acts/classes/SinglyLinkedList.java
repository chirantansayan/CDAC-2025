package com.cdac.acts.classes;

import com.cdac.acts.interfaces.List;

public class SinglyLinkedList implements List {
	private Node head;
	public SinglyLinkedList() {
		head = null;
	}
	@Override
	public void AddAtFront(int element) {
		Node newNode = new Node();
		newNode.data = element;
		newNode.next = head;
		head = newNode;
	}

	@Override
	public boolean isEmpty() {
		if (head == null) {
			return true;
		}
		return false;
	}
	
	@Override
	public boolean Search(int element) {
		if(head == null)
		{
			return false;
		}
		if(head.data == element) {
		return true;
		}
		return false;
	}
	@Override
	public void print() {
		Node current = head;
		if(current != null) {
			System.out.print(current.data+" ");
			current = current.next;
		}
		System.out.println();
	}
	
	
}
