/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
      
        if (root == null) return null;
        // 1. if cur is p or q, return itself;
        // 2. one null, another not null, return the non null one;
        // 3. both not null, return itself;
        if (root == p || root == q){
            return root;
        }
        TreeNode leftBranch = lowestCommonAncestor(root.left, p, q);
        TreeNode rightBranch =  lowestCommonAncestor(root.right, p, q);
        if (leftBranch != null && rightBranch != null){
            return root;
        }
        if (leftBranch != null && rightBranch == null) return leftBranch;
        if (leftBranch == null && rightBranch != null) return rightBranch;
        return null;

    }
}