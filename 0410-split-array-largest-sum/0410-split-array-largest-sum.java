class Solution {

    int[][] dp;
    int[] prefix;

    public int splitArray(int[] nums, int k) {

        int n = nums.length;

        dp = new int[n][k + 1];
        prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(nums, 0, k);
    }

    private int solve(int[] nums, int start, int k) {

        if (k == 1) {
            return prefix[nums.length] - prefix[start];
        }

        if (dp[start][k] != -1) {
            return dp[start][k];
        }

        int minMax = Integer.MAX_VALUE;

        for (int i = start; i <= nums.length - k; i++) {

            int currentSum = prefix[i + 1] - prefix[start];

            int remaining = solve(nums, i + 1, k - 1);

            int currentMax = Math.max(currentSum, remaining);

            minMax = Math.min(minMax, currentMax);
        }

        return dp[start][k] = minMax;
    }
}