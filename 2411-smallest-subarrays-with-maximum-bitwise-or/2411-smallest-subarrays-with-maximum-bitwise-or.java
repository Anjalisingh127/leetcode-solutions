class Solution {
    public int[] smallestSubarrays(int[] nums) {
        int n = nums.length;

        int[] ans = new int[n];
        int[] last = new int[32];

        for (int i = 0; i < 32; i++) {
            last[i] = -1;
        }

        for (int i = n - 1; i >= 0; i--) {

            for (int bit = 0; bit < 32; bit++) {
                if ((nums[i] & (1 << bit)) != 0) {
                    last[bit] = i;
                }
            }

            int farthest = i;

            for (int bit = 0; bit < 32; bit++) {
                farthest = Math.max(farthest, last[bit]);
            }

            ans[i] = farthest - i + 1;
        }

        return ans;
    }
}
