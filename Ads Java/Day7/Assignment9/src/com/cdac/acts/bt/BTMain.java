package com.cdac.acts.bt;

public class BTMain {

	public static void testTraversal01() {
		BinaryTree bt01 = new BinaryTree();
		bt01.buildTree01();

		NodeHeight leaves = new NodeHeight();
		System.out.println("Binary Tree height = " + leaves.height(bt01.root));

		System.out.println("1. Preorder traversal ...");
		bt01.order();
	}

	public static void main(String[] args) {
		testTraversal01();
	}

}