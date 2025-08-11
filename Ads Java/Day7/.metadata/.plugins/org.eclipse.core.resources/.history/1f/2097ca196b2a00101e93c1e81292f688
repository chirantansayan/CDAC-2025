package com.cdac.acts.classes;

public class BTMain {

	public static void testTraversal01() {
		BinaryTree bt01 = new BinaryTree();
		bt01.buildTree01();
		
		CountNodes nodes = new CountNodes();
		System.out.println("Count of nodes is = " + nodes.nodeCount(bt01.root));
		
		LeafNodes leaves = new LeafNodes();
		System.out.println("Count of leaves is = " + leaves.leafCount(bt01.root));
		
		ValueNodes values = new ValueNodes();
		System.out.println("Count of value 8 nodes = " + values.valueCount(8, bt01.root));

		System.out.println("1. Preorder traversal ...");
		bt01.order();
	}

	public static void main(String[] args) {
		testTraversal01();
	}

}