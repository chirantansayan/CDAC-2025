package com.cdac.acts.classes;

import com.cdac.acts.interfaces.HashTable;

public class HashtableLL implements HashTable{
	private SinglyLinkedList[] buckets;
	private int size;
	private int bucketID;
	public HashtableLL() {
		size = 10;
		buckets= new SinglyLinkedList[size];
		for(int i = 0; i<size; ++i) {
			buckets[i] = new SinglyLinkedList();
		}
	}
	private int ModN(int key) {
		return key % size;
	}

	@Override
	public void insert(int key) {
		bucketID = ModN(key);
		System.out.println("Sorting Key "+key+" in BucketID # "+bucketID);
		buckets[bucketID].AddAtFront(key); 
	}

	@Override
	public boolean search(int key) {
		int bucketID = ModN(key);
		return buckets[bucketID].Search(key);
	}

}
