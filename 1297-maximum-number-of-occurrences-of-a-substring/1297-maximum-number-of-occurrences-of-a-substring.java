class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {

        HashMap<String, Integer> map = new HashMap<>();

        int[] freq = new int[26];
        int distinct = 0;
        int maxFrequency = 0;

        int left = 0;

        for (int right = 0; right < s.length(); right++) {

            int index = s.charAt(right) - 'a';

            if (freq[index] == 0) {
                distinct++;
            }

            freq[index]++;

            if (right - left + 1 > minSize) {

                int removeIndex = s.charAt(left) - 'a';

                freq[removeIndex]--;

                if (freq[removeIndex] == 0) {
                    distinct--;
                }

                left++;
            }

            if (right - left + 1 == minSize &&
                distinct <= maxLetters) {

                String sub = s.substring(left, right + 1);

                int count = map.getOrDefault(sub, 0) + 1;

                map.put(sub, count);

                maxFrequency = Math.max(maxFrequency, count);
            }
        }

        return maxFrequency;
    }
}
