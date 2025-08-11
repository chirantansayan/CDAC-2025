package com.cdac.acts.main;

import java.util.Arrays;

import com.cdac.acts.classes.Queue;

public class QueueMain<A> extends Queue<A> {
	public static void main(String[] args) {

		{
			Queue queue = new Queue(5);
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
