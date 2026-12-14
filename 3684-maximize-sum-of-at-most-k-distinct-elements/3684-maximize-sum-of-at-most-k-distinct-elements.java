class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        int n = nums.length;

        Arrays.sort(nums);

        int[] temp = new int[k];
        int count = 0;

        for (int i = n - 1; i >= 0 && count < k; i--) {

            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (temp[j] == nums[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                temp[count] = nums[i];
                count++;
            }
        }

        return Arrays.copyOf(temp, count);
    }
}