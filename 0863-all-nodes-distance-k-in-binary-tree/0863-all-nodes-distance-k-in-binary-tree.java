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

    List<Integer> ans = new ArrayList<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        find(root, target, k);
        return ans;
    }

    private int find(TreeNode node, TreeNode target, int k) {

        if (node == null) return -1;

        if (node == target) {
            subtree(node, k);
            return 0;
        }

        int left = find(node.left, target, k);

        if (left != -1) {

            if (left + 1 == k) {
                ans.add(node.val);
            } else {
                subtree(node.right, k - left - 2);
            }

            return left + 1;
        }

        int right = find(node.right, target, k);

        if (right != -1) {

            if (right + 1 == k) {
                ans.add(node.val);
            } else {
                subtree(node.left, k - right - 2);
            }

            return right + 1;
        }

        return -1;
    }

    private void subtree(TreeNode node, int k) {

        if (node == null || k < 0) return;

        if (k == 0) {
            ans.add(node.val);
            return;
        }

        subtree(node.left, k - 1);
        subtree(node.right, k - 1);
    }
}