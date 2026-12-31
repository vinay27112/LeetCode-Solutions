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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        return helper(inorder, postorder, 0, 0, inorder.length, postorder.length);
    }

    TreeNode helper(int[] inorder, int[] postorder, int inStart, int postStart, int inEnd, int postEnd) {
        if (inStart >= inEnd || postStart >= postEnd)
            return null;
        int rootValue = postorder[postEnd - 1];
        TreeNode root = new TreeNode(rootValue);
        int rootIndex = -1;
        for (int i = inStart; i < inEnd; i++) {
            if (inorder[i] == rootValue) {
                rootIndex = i;
                break;
            }
        }
        int leftSize = rootIndex - inStart;
        root.left = helper(inorder, postorder, inStart, postStart, rootIndex, postStart + leftSize);
        root.right = helper(inorder, postorder, rootIndex + 1, postStart + leftSize, inEnd, postEnd - 1);
        return root;
    }
}