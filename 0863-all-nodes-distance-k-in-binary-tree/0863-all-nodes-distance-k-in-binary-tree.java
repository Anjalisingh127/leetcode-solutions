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

    List<Integer> result = new ArrayList<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        dfs(root, target, k);
        return result;
    }

    private int dfs(TreeNode node, TreeNode target, int k) {

        if (node == null) {
            return -1;
        }

        if (node == target) {
            collect(node, k);
            return 0;
        }

        int left = dfs(node.left, target, k);

        if (left != -1) {

            if (left + 1 == k) {
                result.add(node.val);
            } else {
                collect(node.right, k - left - 2);
            }

            return left + 1;
        }

        int right = dfs(node.right, target, k);

        if (right != -1) {

            if (right + 1 == k) {
                result.add(node.val);
            } else {
                collect(node.left, k - right - 2);
            }

            return right + 1;
        }

        return -1;
    }

    private void collect(TreeNode node, int k) {

        if (node == null || k < 0) {
            return;
        }

        if (k == 0) {
            result.add(node.val);
            return;
        }

        collect(node.left, k - 1);
        collect(node.right, k - 1);
    }
}