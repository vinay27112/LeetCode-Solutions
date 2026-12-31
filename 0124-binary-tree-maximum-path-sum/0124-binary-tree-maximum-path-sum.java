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
class Solution {
    int globalMax = Integer.MIN_VALUE; 

    public int maxPathSum(TreeNode root) {
        calculateBranchSum(root);
        return globalMax;
    }

    private int calculateBranchSum(TreeNode root) {
        if (root == null) return 0;
        int lsum = Math.max(calculateBranchSum(root.left), 0);
        int rsum = Math.max(calculateBranchSum(root.right), 0);
        globalMax = Math.max(globalMax, root.val + lsum + rsum);
        return root.val + Math.max(lsum, rsum);
    }
}
