/**
 * Definition for a binary tree node.
 * public class TreeNode 
   {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) 
       {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 *  }
 */

class Solution 
{
    public int maxDepth(TreeNode root) 
    {
        if (root == null) return 0;

        int curr = 1; 
        //find the longest subtree
        int treeDepth = Math.max(maxDepth(root.left), maxDepth(root.right));

        //add current node to the longest subtree
        return curr + treeDepth;
    }
}
