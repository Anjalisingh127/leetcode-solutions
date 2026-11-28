class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long maxSum = 0;

        for (int i = 0; i < nums.size(); i++) {

            int num = nums.get(i);
            sum += num;

            map.put(num, map.getOrDefault(num, 0) + 1);

            if (i >= k) {

                int remove = nums.get(i - k);

                sum -= remove;

                map.put(remove, map.get(remove) - 1);

                if (map.get(remove) == 0) {
                    map.remove(remove);
                }
            }

            if (i >= k - 1 && map.size() >= m) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}
