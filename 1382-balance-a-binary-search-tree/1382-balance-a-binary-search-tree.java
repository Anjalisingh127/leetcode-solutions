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

    public TreeNode balanceBST(TreeNode root) {

        TreeNode dummy = new TreeNode(0);
        dummy.right = root;

        TreeNode tail = dummy;
        TreeNode rest = tail.right;

        int n = 0;

        while (rest != null) {

            if (rest.left != null) {

                TreeNode temp = rest.left;

                rest.left = temp.right;
                temp.right = rest;

                tail.right = temp;

                rest = temp;
            } 
            else {

                n++;
                tail = rest;
                rest = rest.right;
            }
        }

        int m = Integer.highestOneBit(n + 1) - 1;

        compress(dummy, n - m);

        while (m > 1) {
            m /= 2;
            compress(dummy, m);
        }

        return dummy.right;
    }

    private void compress(TreeNode dummy, int count) {

        TreeNode scanner = dummy;

        for (int i = 0; i < count; i++) {

            TreeNode child = scanner.right;

            if (child == null || child.right == null) {
                return;
            }

            TreeNode grandChild = child.right;

            scanner.right = grandChild;
            child.right = grandChild.left;
            grandChild.left = child;

            scanner = grandChild;
        }
    }
}
