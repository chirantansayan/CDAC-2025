package com.cdac.acts.classes;

import com.cdac.acts.interfaces.SortedList;

public class SortedDList implements SortedList {
	private DListNode head;
	private DListNode tail;

	public SortedDList() {
		head = null;
		tail = null;
	}

	@Override
	public void insert(int element) {
		DListNode newNode = new DListNode(element);

		if (head == null) {
			head = newNode;
			tail = newNode;
			return;
		}

		DListNode current = head;
		while (current != null) {
			if (current.data > element) {
				break;
			}
			current = current.next;
		}

		if (current == head) {
			head.previous = newNode;
			newNode.next = head;
			head = newNode;
			return;
		}

		if (current == null) {
			tail.next = newNode;
			newNode.previous = tail;
			tail = newNode;
			return;
		}

		newNode.next = current;
		newNode.previous = current.previous;
		current.previous.next = newNode;
		current.previous = newNode;
	}

	@Override
	public void print() {
		DListNode current = head;

		while (current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println("");
	}

	@Override
	public void delete(int element) {
		DListNode current = null;
		DListNode delcheck = head;
		while (delcheck.next != null) {
			if (head.data == element) {
				head = head.next;
				delcheck.next = null;
				break;
			} else if (delcheck.data == element) {
				current.next = delcheck.next;
				delcheck.next = null;
				break;
			} else {
				current = delcheck;
				delcheck = delcheck.next;
			}
		}
	}

	@Override
	public void deleteAll(int element) {
		DListNode current = null;
		DListNode delcheck = head;
		while (delcheck.next != null) {
			if (head.data == element) {
				head = head.next;
				delcheck.next = null;
				delcheck = head;
			} else if (delcheck.data == element) {
				current.next = delcheck.next;
				delcheck.next = null;
				delcheck = current.next;
			} else {
				current = delcheck;
				delcheck = delcheck.next;
			}
		}
	}

	@Override
	public boolean search(int element) {
		DListNode search = head;
		if (search.data == element) {
			return true;
		}
		search = head.next;
		while (search.next != null) {
			if (search.data == element) {
				return true;
			}
			search = search.next;
		}
		if (search.data == element && search.next == null) {
			return true;
		}
		return false;
	}

}
