/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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

    public boolean isSubPath(ListNode head, TreeNode root) {

        List<Integer> pattern = new ArrayList<>();

        while (head != null) {
            pattern.add(head.val);
            head = head.next;
        }

        int m = pattern.size();

        if (m == 0) {
            return true;
        }

        int[] lps = new int[m];

        for (int i = 1, len = 0; i < m;) {

            if (pattern.get(i).equals(pattern.get(len))) {
                lps[i++] = ++len;
            } 
            else if (len > 0) {
                len = lps[len - 1];
            } 
            else {
                lps[i++] = 0;
            }
        }

        return dfs(root, 0, pattern, lps);
    }

    private boolean dfs(TreeNode root, int j,
                        List<Integer> pattern, int[] lps) {

        if (root == null) {
            return false;
        }

        while (j > 0 && root.val != pattern.get(j)) {
            j = lps[j - 1];
        }

        if (root.val == pattern.get(j)) {
            j++;
        }

        if (j == pattern.size()) {
            return true;
        }

        return dfs(root.left, j, pattern, lps) ||
               dfs(root.right, j, pattern, lps);
    }
}
