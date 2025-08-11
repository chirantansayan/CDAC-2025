package com.cdac.acts.bt;

public class NodeHeight
{
	public int height(BTNode root) {
		if(root == null)
        {
            return 0;
        }
        if(root.leftChild == null && root.rightChild == null)
        {
            return 0;
        }
        int left = height(root.leftChild);
        int right = height(root.rightChild);
        return 1 + Math.max(left, right);
	}
}
