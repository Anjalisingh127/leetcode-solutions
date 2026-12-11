class Solution {
    int[][] dp;

    public int mctFromLeafValues(int[] arr) {
        int n = arr.length;
        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(arr, 0, n - 1);
    }

    private int solve(int[] arr, int left, int right) {

        if (left == right) {
            return 0;
        }

        if (dp[left][right] != -1) {
            return dp[left][right];
        }

        int minCost = Integer.MAX_VALUE;

        for (int i = left; i < right; i++) {

            int leftCost = solve(arr, left, i);
            int rightCost = solve(arr, i + 1, right);

            int maxLeft = getMax(arr, left, i);
            int maxRight = getMax(arr, i + 1, right);

            int cost = leftCost + rightCost
                     + maxLeft * maxRight;

            minCost = Math.min(minCost, cost);
        }

        return dp[left][right] = minCost;
    }

    private int getMax(int[] arr, int left, int right) {
        int max = 0;

        for (int i = left; i <= right; i++) {
            max = Math.max(max, arr[i]);
        }

        return max;
    }
}
