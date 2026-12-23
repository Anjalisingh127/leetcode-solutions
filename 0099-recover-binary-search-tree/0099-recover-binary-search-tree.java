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
    List<Integer> values = new ArrayList<>();
    int index = 0;

    public void recoverTree(TreeNode root) {

        inorder(root);

        Collections.sort(values);

        index = 0;
        replace(root);
    }

    private void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);

        values.add(root.val);

        inorder(root.right);
    }

    private void replace(TreeNode root) {
        if (root == null) {
            return;
        }

        replace(root.left);

        root.val = values.get(index++);

        replace(root.right);
    }
}
