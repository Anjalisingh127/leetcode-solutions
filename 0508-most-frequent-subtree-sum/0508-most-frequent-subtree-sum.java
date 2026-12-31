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

    Map<Integer, Integer> freq = new HashMap<>();
    int maxFreq = 0;

    public int[] findFrequentTreeSum(TreeNode root) {

        if (root == null) {
            return new int[0];
        }

        dfs(root);

        int[] ans = new int[freq.size()];
        int index = 0;

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == maxFreq) {
                ans[index++] = entry.getKey();
            }
        }

        return Arrays.copyOf(ans, index);
    }

    private int dfs(TreeNode node) {

        if (node == null) {
            return 0;
        }

        int sum = node.val + dfs(node.left) + dfs(node.right);

        int count = freq.getOrDefault(sum, 0) + 1;

        freq.put(sum, count);

        maxFreq = Math.max(maxFreq, count);

        return sum;
    }
}