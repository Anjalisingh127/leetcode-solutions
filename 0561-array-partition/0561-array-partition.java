class Solution {
    public int arrayPairSum(int[] nums) {

        int[] freq = new int[20001];

        for (int num : nums) {
            freq[num + 10000]++;
        }

        int sum = 0;
        boolean pick = true;

        for (int i = 0; i < freq.length; i++) {

            while (freq[i] > 0) {

                if (pick) {
                    sum += i - 10000;
                }

                pick = !pick;
                freq[i]--;
            }
        }

        return sum;
    }
}
