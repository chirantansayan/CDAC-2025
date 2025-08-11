package com.cdac.acts.classes;

import java.util.Arrays;

import com.cdac.acts.queue.QueueADT;

public class QueueOp<A> implements QueueADT<A> {
	private int rear, front;
	A[] arr;

	@Override
	public void Enqueue(A element) throws CustomException {
		if (!isFull()) {
			++rear;
			arr[rear] = element;
		} else {
			throw new CustomException("Queue is FULL!");
		}
	}

	@Override
	public A Dequeue() throws CustomException {
		if (!isEmpty()) {
			++front;
			return arr[front];
		} else {
			throw new CustomException("Queue is EMPTY!");
		}

	}

	@Override
	public boolean isFull() {
		if (rear == arr.length) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isEmpty() {
		if (rear == front) {
			return true;
		} else {
			return false;
		}
	}

	public A[] getArr() {
		return arr;
	}

	public void setArr(A[] arr) {
		this.arr = arr;
	}
		public static void main(String[] args) throws CustomException 
		{

			{
				QueueOp queue = new QueueOp();
				queue.Enqueue(12);
				queue.Enqueue(10);
				queue.Enqueue(16);
				queue.Enqueue(19);
				queue.Enqueue(11);

				System.out.println(Arrays.toString(queue.getArr()));

				System.out.println(queue.Dequeue());
				System.out.println(queue.Dequeue());
				
			}
		}
	}