class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {

        Arrays.sort(nums);

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] < 0 && k > 0) {
                nums[i] = -nums[i];
                k--;
            }

            sum += nums[i];
        }

        if (k % 2 == 1) {
            int min = Integer.MAX_VALUE;

            for (int num : nums) {
                min = Math.min(min, num);
            }

            sum -= 2 * min;
        }

        return sum;
    }
}
