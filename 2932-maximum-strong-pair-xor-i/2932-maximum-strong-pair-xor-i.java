class Solution {
    public int maximumStrongPairXor(int[] nums) {
        Arrays.sort(nums);

        int maxXor = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {

                if (nums[j] - nums[i] > nums[i]) {
                    break;
                }

                int xor = nums[i] ^ nums[j];
                maxXor = Math.max(maxXor, xor);
            }
        }

        return maxXor;
    }
}
