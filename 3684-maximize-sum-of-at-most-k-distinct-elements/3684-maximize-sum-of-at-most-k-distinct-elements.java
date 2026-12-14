class Solution {
    public int[] maxKDistinct(int[] nums, int k) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        Integer[] arr = set.toArray(new Integer[0]);

        Arrays.sort(arr, Collections.reverseOrder());

        int size = Math.min(k, arr.length);
        int[] ans = new int[size];

        for (int i = 0; i < size; i++) {
            ans[i] = arr[i];
        }

        return ans;
    }
}