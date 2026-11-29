class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int maxFreq = 1;

        for (int right = 0; right < n; right++) {
            int left = 0;
            int low = 0;
            int high = right;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                long cost = (long) nums[right] * (right - mid + 1)
                            - (prefix[right + 1] - prefix[mid]);

                if (cost <= k) {
                    left = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            maxFreq = Math.max(maxFreq, right - left + 1);
        }

        return maxFreq;
    }
}
