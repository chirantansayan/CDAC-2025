package com.cdac.acts.classes;

public class BTNode 
{
	public int data;
	public BTNode leftChild;
	public BTNode rightChild;
	
	public BTNode() {
		leftChild = null;
		rightChild = null;
	}
	public BTNode(int data)
	{
		this.data = data;
		this.leftChild = null;
		this.rightChild = null;
	}
}
