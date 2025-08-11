package com.cdac.acts.classes;

public class LeafNodes
{
	private static int count = 0;
	
	public int leafCount(BTNode root)
	{
		if(root == null)
		{
			return count;
		}
		if(root.leftChild != null)
		{
			leafCount(root.leftChild);
		}
		if(root.rightChild != null)
		{
			leafCount(root.rightChild);
		}
		if(root.leftChild == null && root.rightChild == null)
		{
			count++;
		}
		return count;
	}
}
