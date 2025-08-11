package com.cdac.acts.classes;

import com.cdac.acts.interfaces.HashTable;

public class HashTableOP {
	public static void test01(HashTable ht) {
		System.out.println("--------Inserting---------");
		Integer[] keysToinsert = {10,20,11,12,13,14,15};
		for(int key: keysToinsert) {
			ht.insert(key);
		
		}
		int k = 12;
		if(ht.search(k)) {
			System.out.println(k+" Found!");
		}else {
			System.out.println(k+" Not Found!");
		}
	}
	public static void main(String[] args)
	{
		HashTable ht = new HashtableLL();
		//HashTable ht = new HashTableLP();
		test01(ht);
	}
}
