package com.cdac.acts.classes;

public class BinaryTree {
	BTNode root;
	
	public BinaryTree() {
		root = null;
	}

	public void buildTree01() {
		BTNode n1 = new BTNode(5);
		BTNode n2 = new BTNode(1);
		BTNode n3 = new BTNode(3);
		BTNode n4 = new BTNode(2);
		BTNode n5 = new BTNode(8);
		BTNode n6 = new BTNode(8);
		
		n1.leftChild = n2;
		n1.rightChild = n3;
		
		n2.leftChild = n4;
		
		n3.leftChild = n6;
		n3.rightChild = n5;
		root = n1;
	}

	private void preorder(BTNode root) {
		if (root == null) {
			return;
		}
		System.out.print(root.data + " ");
		
		if (root.leftChild != null) {
			preorder(root.leftChild);
		}

		if (root.rightChild != null) {
			preorder(root.rightChild);
		}
	}
	private void postorder(BTNode root) {
		if (root == null) {
			return;
		}
		if (root.leftChild != null) {
			postorder(root.leftChild);
		}
		if (root.rightChild != null) {
			postorder(root.rightChild);	
		}
		System.out.print(root.data + " ");
	}
	public void order() {
		preorder(root);
		System.out.println("\n2. PostOrder Traversal......");
		postorder(root);
	}
}
