class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {

        int[] indegree = new int[n];

        for (int i = 0; i < n; i++) {

            if (leftChild[i] != -1) {
                if (++indegree[leftChild[i]] > 1) {
                    return false;
                }
            }

            if (rightChild[i] != -1) {
                if (++indegree[rightChild[i]] > 1) {
                    return false;
                }
            }
        }

        int root = -1;

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                if (root != -1) {
                    return false;
                }
                root = i;
            }
        }

        if (root == -1) {
            return false;
        }

        boolean[] visited = new boolean[n];

        return dfs(root, leftChild, rightChild, visited) == n;
    }

    private int dfs(int node, int[] leftChild,
                    int[] rightChild, boolean[] visited) {

        if (node == -1 || visited[node]) {
            return 0;
        }

        visited[node] = true;

        return 1
            + dfs(leftChild[node], leftChild, rightChild, visited)
            + dfs(rightChild[node], leftChild, rightChild, visited);
    }
}
