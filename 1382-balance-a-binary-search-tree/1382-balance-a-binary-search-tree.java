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

        List<TreeNode> nodes = new ArrayList<>();

        inorder(root, nodes);

        return buildTree(nodes, 0, nodes.size() - 1);
    }

    private void inorder(TreeNode root, List<TreeNode> nodes) {

        if (root == null) {
            return;
        }

        inorder(root.left, nodes);

        nodes.add(root);

        inorder(root.right, nodes);
    }

    private TreeNode buildTree(List<TreeNode> nodes,
                               int left, int right) {

        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        TreeNode root = nodes.get(mid);

        root.left = buildTree(nodes, left, mid - 1);

        root.right = buildTree(nodes, mid + 1, right);

        return root;
    }
}
