package com.cdac.acts.classes;

public class ValueNodes
{
	private static int count = 0;
	
	public int valueCount(int value, BTNode root)
	{
		if(root == null)
		{
			return count;
		}
		if(root.data == value)
		{
			count++;
		}
		if(root.leftChild != null)
		{
			valueCount(value, root.leftChild);
		}
		if(root.rightChild != null)
		{
			valueCount(value, root.rightChild);
		}
		return count;
	}
}
