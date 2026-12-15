class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return solve(nums, 0, dp);
    }

    private boolean solve(int[] nums, int index, int[] dp) {

        if (index >= nums.length - 1) {
            return true;
        }

        if (dp[index] != -1) {
            return dp[index] == 1;
        }

        int maxJump = nums[index];

        for (int jump = 1; jump <= maxJump; jump++) {

            if (solve(nums, index + jump, dp)) {
                dp[index] = 1;
                return true;
            }
        }

        dp[index] = 0;
        return false;
    }
}
