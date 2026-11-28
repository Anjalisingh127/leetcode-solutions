class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {

        int n = nums.size();

        Map<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long maxSum = 0;

        for (int i = 0; i < k; i++) {
            sum += nums.get(i);
            map.put(nums.get(i),
                    map.getOrDefault(nums.get(i), 0) + 1);
        }

        if (map.size() >= m) {
            maxSum = sum;
        }

        for (int i = k; i < n; i++) {

            int outgoing = nums.get(i - k);

            sum -= outgoing;

            map.put(outgoing, map.get(outgoing) - 1);

            if (map.get(outgoing) == 0) {
                map.remove(outgoing);
            }

            int incoming = nums.get(i);

            sum += incoming;

            map.put(incoming,
                    map.getOrDefault(incoming, 0) + 1);

            if (map.size() >= m) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}
