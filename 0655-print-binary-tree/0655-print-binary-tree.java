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
    public List<List<String>> printTree(TreeNode root) {

        List<List<String>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        int height = getHeight(root);

        int rows = height + 1;
        int cols = (int) Math.pow(2, rows) - 1;

        for (int i = 0; i < rows; i++) {

            List<String> row = new ArrayList<>();

            for (int j = 0; j < cols; j++) {
                row.add("");
            }

            result.add(row);
        }

        Queue<Object[]> queue = new LinkedList<>();

        queue.offer(new Object[]{root, 0, (cols - 1) / 2});

        while (!queue.isEmpty()) {

            Object[] current = queue.poll();

            TreeNode node = (TreeNode) current[0];
            int r = (int) current[1];
            int c = (int) current[2];

            result.get(r).set(c, String.valueOf(node.val));

            int offset = (int) Math.pow(2, height - r - 1);

            if (node.left != null) {
                queue.offer(new Object[]{
                    node.left, r + 1, c - offset
                });
            }

            if (node.right != null) {
                queue.offer(new Object[]{
                    node.right, r + 1, c + offset
                });
            }
        }

        return result;
    }

    private int getHeight(TreeNode root) {

        if (root == null) {
            return -1;
        }

        return 1 + Math.max(
            getHeight(root.left),
            getHeight(root.right)
        );
    }
}
