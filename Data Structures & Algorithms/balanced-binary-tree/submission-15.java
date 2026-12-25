/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution 
{
    boolean balanced = true;

    public boolean isBalanced(TreeNode root) 
    {
        if (root == null) return true;

        findHeight(root);
        return balanced;
    }

    public int findHeight(TreeNode root)
    {
        if (root == null) return 0;

        int leftHeight = findHeight(root.left);
        int rightHeight = findHeight(root.right);

        int diff = Math.abs(leftHeight - rightHeight);

        if (diff <= 1) return 1 + Math.max(leftHeight, rightHeight);
        else
        {
            balanced = false;
            return diff;
        }
    }
}
