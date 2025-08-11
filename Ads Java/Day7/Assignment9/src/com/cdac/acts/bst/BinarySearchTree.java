package com.cdac.acts.bst;

import com.cdac.acts.bt.BTNode;

public class BinarySearchTree {
	int value = 0;
	BTNode root, curry;

	public BinarySearchTree() {
		root = null;
	}

	public void insert(int element) {
		BTNode newNode = new BTNode(element);

		if (root == null) {
			root = newNode;
			return;
		}

		BTNode current = root;
		while (current != null) {
			if (element < current.data) {
				if (current.leftChild == null) {
					current.leftChild = newNode;
					return;
				}
				current = current.leftChild;
			} else {
				if (current.rightChild == null) {
					current.rightChild = newNode;
					return;
				}
				current = current.rightChild;
			}
		}
	}

	private void printUsingInorder(BTNode root) {
		if (root == null) {
			return;
		}

		if (root.leftChild != null) {
			printUsingInorder(root.leftChild);
		}

		System.out.print(root.data + " ");

		if (root.rightChild != null) {
			printUsingInorder(root.rightChild);
		}
	}

	public void print() {
		System.out.println("BST elements are ...");
		printUsingInorder(root);
		System.out.println();
		System.out.println("Smallest node = " + findSmallest(root));
		System.out.println("Largest node = " + findLargest(root));
		delete(12, root);
		System.out.println("After Deletion of Inorder predecessor are .......");
		printUsingInorder(root);
	}

	public int findSmallest(BTNode root) {
		if (root == null) {
			return 0;
		}
		if (root.leftChild != null) {
			findSmallest(root.leftChild);
		} else {
			value = root.data;
			return value;
		}
		return value;
	}

	public int findLargest(BTNode root) {
		if (root == null) {
			return 0;
		}
		if (root.rightChild != null) {
			findLargest(root.rightChild);
		} else {
			value = root.data;
			return value;
		}
		return value;
	}

	public void delete(int element, BTNode root)
	{
		if (root == null) {
			return;
		}
		BTNode current = root;
		BTNode parent = null;

		while (current != null) {
			if (element == current.data) {
				break;
			}
			parent = current;

			if (element < current.data) {
				current = current.leftChild;
			} else {
				current = current.rightChild;
			}
		}

		if (current == null) {
			return;
		}
		if (current.leftChild == null && current.rightChild == null) {
			if (current == root) {
				root = null;
				return;
			}
			if (current == parent.leftChild) {
				parent.leftChild = null;
			} else {
				parent.rightChild = null;
			}
			return;
		}

		BTNode childOfCurrent = null;

		if (current.leftChild == null) {
			childOfCurrent = current.rightChild;
		}
		if (current.rightChild == null) {
			childOfCurrent = current.leftChild;
		}
		if (childOfCurrent != null) {
			if (current == parent.leftChild) {
				parent.leftChild = childOfCurrent;
			} else {
				parent.rightChild = childOfCurrent;
			}
			return;
		}

		BTNode InorderPredecessorParent = current;
		BTNode InorderPredecessor = current.leftChild;

		while (InorderPredecessor.rightChild != null)
		{
			InorderPredecessorParent = InorderPredecessor;
			InorderPredecessor = InorderPredecessor.rightChild;
		}
		
		int data = current.data;
		current.data = InorderPredecessor.data;
		InorderPredecessor.data = data;
		if (InorderPredecessor == InorderPredecessorParent.rightChild)
		{
			InorderPredecessorParent.rightChild = InorderPredecessor.leftChild;
		}
		else
		{
			InorderPredecessorParent.leftChild = InorderPredecessor.rightChild;
		}
		return;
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
	public void order() {
		preorder(root);
	}
}
