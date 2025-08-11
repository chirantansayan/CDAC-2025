package com.cdac.acts.sorted;
public class SortedSinglyList implements SortedList {
	SList head;
	
	public SortedSinglyList() {
		head = null;
	}

	@Override
	public void insert(int element) {
		SList newNode = new SList();
		newNode.data = element;
		newNode.next = null;
		
		if (head == null) {
			head = newNode;
			return;
		}

		SList current = head;
		SList previous = null;
		while (current != null) {
			if (current.data > newNode.data) {
				break;
			}
			previous = current;
			current = current.next;
		}

		if (previous == null) {
			newNode.next = head;
			head = newNode;
			return;
		}

		previous.next = newNode;
		newNode.next = current;
	}

	@Override
	public void delete(int element) {
		SList current = null;
		SList delcheck = head;
		while(delcheck.next != null)
		{
			if(head.data == element)
			{
				head = head.next;
				delcheck.next = null;
				break;
			}
			else if(delcheck.data == element)
			{
				current.next = delcheck.next;
				delcheck.next = null;
				break;
			}
			else
			{
				current = delcheck;
				delcheck = delcheck.next;
			}
		}
	}

	@Override
	public void deleteAll(int element) {
		SList current = null;
		SList delcheck = head;
		while(delcheck.next != null)
		{
			if(head.data == element)
			{
				head = head.next;
				delcheck.next = null;
				delcheck = head;
			}
			else if(delcheck.data == element)
			{
				current.next = delcheck.next;
				delcheck.next = null;
				delcheck = current.next;
			}
			else
			{
				current = delcheck;
				delcheck = delcheck.next;
			}
		}
	}

	@Override
	public boolean search(int element) {
		SList search = head;
		if(search.data == element)
		{
			 return true;
		}
		search = head.next;
		while(search.next != null)
		{
			if(search.data == element)
			{
				return true;
			}
			search = search.next;
		}
		if(search.data == element && search.next == null)
		{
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
