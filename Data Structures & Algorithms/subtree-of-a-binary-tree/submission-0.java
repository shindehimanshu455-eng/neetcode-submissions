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
 * 
 */

class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // If the main tree is empty, it can't contain a subRoot (which is at least 1 node)
        if (root == null) return false;
        
        // If the trees are identical starting here, we found it!
        if (isSameTree(root, subRoot)) return true;
        
        // Otherwise, check the left and right children of the main tree
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode p, TreeNode q) {
        // If both are null, they are identical
        if (p == null && q == null) return true;
        
        // If one is null or values differ, they are not identical
        if (p == null || q == null || p.val != q.val) return false;
        
        // Check children recursively
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}