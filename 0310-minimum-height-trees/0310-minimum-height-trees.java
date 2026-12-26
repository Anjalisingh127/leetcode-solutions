class Solution {

    private int bfs(int start, List<List<Integer>> adj,
                    int[] parent) {

        int n = adj.size();
        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;

        int farthest = start;

        while (!queue.isEmpty()) {

            int curr = queue.poll();
            farthest = curr;

            for (int neighbor : adj.get(curr)) {

                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = curr;
                    queue.offer(neighbor);
                }
            }
        }

        return farthest;
    }

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        List<Integer> result = new ArrayList<>();

        if (n == 1) {
            result.add(0);
            return result;
        }

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        
        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        int A = bfs(0, adj, parent);

        Arrays.fill(parent, -1);

        int B = bfs(A, adj, parent);

        List<Integer> path = new ArrayList<>();

        int curr = B;

        while (curr != -1) {
            path.add(curr);
            curr = parent[curr];
        }

        int len = path.size();

        result.add(path.get(len / 2));

        if (len % 2 == 0) {
            result.add(path.get(len / 2 - 1));
        }

        return result;
    }
}