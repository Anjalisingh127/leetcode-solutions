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
    int sum = 0;

    public int sumNumbers(TreeNode root) {
        StringBuilder path = new StringBuilder();
        dfs(root, path);
        return sum;
    }

    private void dfs(TreeNode root, StringBuilder path) {
        if (root == null) {
            return;
        }

        path.append(root.val);

        if (root.left == null && root.right == null) {
            sum += Integer.parseInt(path.toString());
        } else {
            dfs(root.left, path);
            dfs(root.right, path);
        }

        path.deleteCharAt(path.length() - 1);
    }
}
