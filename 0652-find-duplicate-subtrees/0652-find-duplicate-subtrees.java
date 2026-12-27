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
    Map<String, Integer> map = new HashMap<>();
    Map<Integer, Integer> count = new HashMap<>();
    List<TreeNode> result = new ArrayList<>();

    int id = 1;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        serialize(root);
        return result;
    }

    private int serialize(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = serialize(root.left);
        int right = serialize(root.right);

        String key = root.val + "," + left + "," + right;

        int currId = map.getOrDefault(key, 0);

        if (currId == 0) {
            currId = id++;
            map.put(key, currId);
        }

        int freq = count.getOrDefault(currId, 0) + 1;
        count.put(currId, freq);

        if (freq == 2) {
            result.add(root);
        }

        return currId;
    }
}