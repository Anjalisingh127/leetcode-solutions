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

    public boolean isValidBST(TreeNode root) {

        if (root == null) {
            return true;
        }

        if (root.left != null &&
            findMax(root.left) >= root.val) {
            return false;
        }

        if (root.right != null &&
            findMin(root.right) <= root.val) {
            return false;
        }

        return isValidBST(root.left) &&
               isValidBST(root.right);
    }

    private int findMax(TreeNode root) {

        if (root == null) {
            return Integer.MIN_VALUE;
        }

        return Math.max(root.val,
               Math.max(findMax(root.left),
                        findMax(root.right)));
    }

    private int findMin(TreeNode root) {

        if (root == null) {
            return Integer.MAX_VALUE;
        }

        return Math.min(root.val,
               Math.min(findMin(root.left),
                        findMin(root.right)));
    }
}
