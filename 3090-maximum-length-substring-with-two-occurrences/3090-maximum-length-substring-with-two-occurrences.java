class Solution {
    public int maximumLengthSubstring(String s) {
        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                int[] freq = new int[26];
                boolean valid = true;

                for (int k = i; k <= j; k++) {
                    freq[s.charAt(k) - 'a']++;

                    if (freq[s.charAt(k) - 'a'] > 2) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }

        return maxLen;
    }
}
