class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {

        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        for (int i = 0; i < n; i++) {

            int left = leftChild[i];
            int right = rightChild[i];

            if (left != -1) {
                if (parent[left] != -1) {
                    return false;
                }
                parent[left] = i;
            }

            if (right != -1) {
                if (parent[right] != -1) {
                    return false;
                }
                parent[right] = i;
            }
        }

        int root = -1;

        for (int i = 0; i < n; i++) {
            if (parent[i] == -1) {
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

        int left = dfs(leftChild[node], leftChild, rightChild, visited);
        int right = dfs(rightChild[node], leftChild, rightChild, visited);

        return 1 + left + right;
    }
}
