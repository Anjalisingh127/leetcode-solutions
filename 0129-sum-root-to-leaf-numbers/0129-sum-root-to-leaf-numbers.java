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
    public int sumNumbers(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        dfs(root, "", list);

        int sum = 0;
        for (int num : list) {
            sum += num;
        }

        return sum;
    }

    private void dfs(TreeNode root, String path, List<Integer> list) {
        if (root == null) {
            return;
        }

        path += root.val;

        if (root.left == null && root.right == null) {
            list.add(Integer.parseInt(path));
            return;
        }

        dfs(root.left, path, list);
        dfs(root.right, path, list);
    }
}
