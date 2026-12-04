class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int maxLen = Math.min(n, 2);

        int[] primes = {2, 3, 5, 7};

        for (int i = 0; i < n; i++) {
            int used = 0;

            for (int j = i; j < n; j++) {
                int num = nums[j];
                int mask = 0;

                for (int k = 0; k < 4; k++) {
                    if (num % primes[k] == 0) {
                        mask |= (1 << k);

                        while (num % primes[k] == 0) {
                            num /= primes[k];
                        }
                    }
                }

                if ((used & mask) != 0) {
                    break;
                }

                used |= mask;

                maxLen = Math.max(maxLen, j - i + 1);
            }
        }

        return maxLen;
    }
}
