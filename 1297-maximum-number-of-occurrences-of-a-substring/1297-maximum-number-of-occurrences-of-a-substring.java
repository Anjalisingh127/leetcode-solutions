class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {

        int maxFrequency = 0;

        for (int len = minSize; len <= maxSize; len++) {

            HashMap<String, Integer> map = new HashMap<>();

            for (int i = 0; i <= s.length() - len; i++) {

                String sub = s.substring(i, i + len);

                HashSet<Character> set = new HashSet<>();

                for (int j = 0; j < sub.length(); j++) {
                    set.add(sub.charAt(j));
                }

                if (set.size() <= maxLetters) {
                    map.put(sub, map.getOrDefault(sub, 0) + 1);
                }
            }

            for (int freq : map.values()) {
                maxFrequency = Math.max(maxFrequency, freq);
            }
        }

        return maxFrequency;
    }
}
