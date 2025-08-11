package com.cdac.acts.bst;

public class MainBST
{
	public static void testBST()
	{
		BinarySearchTree bst01 = new BinarySearchTree();
		
		int[] valuesToInsert = {10, 5, 8,20, 15, 30, 1, 12};

		for (int value : valuesToInsert) {
			bst01.insert(value);
		}		
		bst01.print();
		System.out.println("\nPreorder traversal is ......");
		bst01.order();
	}

	public static void main(String[] args)
	{
		testBST();
	}
}
