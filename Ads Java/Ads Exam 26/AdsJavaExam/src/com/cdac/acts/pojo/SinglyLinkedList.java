package com.cdac.acts.pojo;

import com.cdac.acts.node.Node;

public class SinglyLinkedList
{
	private Node front;
	private Node rear;
	
	public SinglyLinkedList()
	{
		front = null;
		rear = null;
	}
	
	public void addLast(int element)
	{
		Node newNode = new Node(element);
		if(rear == null)
		{
			rear = newNode;
		}
		else
		{
			if(front == null)
			{
				front = rear;
				front.setNext(newNode);
			}
			rear.setNext(newNode);
			rear = newNode;
		}
	}
	public boolean isEmpty()
	{
		if(front == rear)
		{
			return true;
		}
		return false;
	}
	public void removeAll(int element)
	{
		if(isEmpty())
		{
			throw new RuntimeException("Error: Remove operation denied, Singly Linked List is EMPTY!");
		}
		if(front == null && rear.getData() == element)
		{
			rear = null;
			return;
		}
		
		Node current = front;
		Node temp = front.getNext();
		while(current != null)
		{
			if(front.getData() == element)
			{
				front = front.getNext();
			}
			else if(temp == null)
			{
				break;
			}
			else if(temp.getData() == element)
			{
				current.setNext(temp.getNext());
			}
			
			if(temp == rear)
			{
				rear = current;
				if(rear == front)
				{
					rear = null;
				}
			}
			current = current.getNext();
			if(current != null)
			{
				temp = current.getNext();
			}
		}
	}
	public void list()
	{
		if(isEmpty())
		{
			throw new RuntimeException("Error: Print operation denied, Singly Linked List is EMPTY!");
		}
		if(front == null)
		{
			System.out.print(rear.getData());
			return;
		}
		
		Node current = front;
		while(current != null)
		{
			System.out.print(current.getData() + " ");
			current = current.getNext();
		}
	}
	public void getPairsSum(int sum)
	{
		if(isEmpty())
		{
			throw new RuntimeException("Error: SumPair operation denied, Singly Linked List is EMPTY!");
		}
		if(front == null || front.getNext() == null)
		{
			throw new RuntimeException("Error: SumPair operation denied, Singly Linked List does NOT have a PAIR!");
		}
		
		int[] array = new int[10];
		int i = 0;
		Node current = front;
		Node temp = front.getNext();
		while(current != null)
		{
			if(temp == null)
			{
				break;
			}
			if(current.getData() + temp.getData() == sum)
			{
				array[i] = current.getData();
				array[i+1] = temp.getData();
			}
			
			//The limitation of not using built-in data structures is it can only check adjacent nodes.
			
			i++;
			current = current.getNext();
			if(current != null)
			{
				temp = current.getNext();
			}
		}
		
		System.out.println("The pairs are :-");
		int j = 0;
		while(j <= i)
		{
			for(int k = 0; k < 2; k++)
			{
				System.out.print(array[j] + ", ");
				j++;
			}
			System.out.println();
		}
	}
}
