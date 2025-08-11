package com.cdac.acts.classes;

public class CountNodes
{
	private static int count = 0;
	
	public int nodeCount(BTNode root)
	{
		if(root == null)
		{
			return count;
		}
		count++;
		if(root.leftChild != null)
		{
			nodeCount(root.leftChild);
		}
		if(root.rightChild != null)
		{
			nodeCount(root.rightChild);
		}
		return count;
	}
}
