class Solution {
    public int minSumOfLengths(int[] arr, int target) {

        int n = arr.length;

        int[] best = new int[n];

        int INF = Integer.MAX_VALUE;

        int left = 0;
        int sum = 0;
        int ans = INF;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            while (sum > target) {
                sum -= arr[left];
                left++;
            }

            best[right] = (right > 0) ? best[right - 1] : INF;

            if (sum == target) {

                int length = right - left + 1;

                if (left > 0 && best[left - 1] != INF) {

                    ans = Math.min(ans,
                                   length + best[left - 1]);
                }

                best[right] = Math.min(best[right], length);
            }
        }

        return ans == INF ? -1 : ans;
    }
}
