package com.cdac.acts.queue;

import com.cdac.acts.classes.CustomException;

public interface QueueADT<A> {
	void Enqueue(A element) throws CustomException;

	A Dequeue() throws CustomException;

	boolean isFull();

	boolean isEmpty();
}
