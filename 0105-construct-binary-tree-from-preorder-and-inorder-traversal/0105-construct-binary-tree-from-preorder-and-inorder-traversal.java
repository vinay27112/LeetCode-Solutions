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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return helper(preorder, inorder, 0, preorder.length, 0, inorder.length);
    }

    TreeNode helper(int[] preorder, int[] inorder, int preStart, int preEnd, int inStart, int inEnd) {
        if (preStart >= preEnd || inStart >= inEnd)
            return null;
        int rootValue = preorder[preStart];
        TreeNode root = new TreeNode(rootValue);
        int rootIndex = -1;
        for (int k = inStart; k < inEnd; k++) {
            if (inorder[k] == rootValue) {
                rootIndex = k;
                break;
            }
        }
        int leftSize = rootIndex - inStart;
        root.left = helper(preorder, inorder, preStart + 1, preStart + 1 + leftSize, inStart, rootIndex);
        root.right = helper(preorder, inorder, preStart + 1 + leftSize, preEnd, rootIndex + 1, inEnd);
        return root;
    }
}