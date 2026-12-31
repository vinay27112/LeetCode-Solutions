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
    public int helper(TreeNode node, long sum) {
        if(node == null) return 0;
        int left = helper(node.left, sum - node.val);
        int right = helper(node.right, sum - node.val);
        return (sum - node.val) == 0 ? 1 + left + right : left + right;
    }
    public int pathSum(TreeNode root, int targetSum) {
        if(root == null) return 0;
        int curr = helper(root, targetSum);
        int leftPath = pathSum(root.left, targetSum);
        int rightPath = pathSum(root.right, targetSum);
        return curr + leftPath + rightPath;
    }
}