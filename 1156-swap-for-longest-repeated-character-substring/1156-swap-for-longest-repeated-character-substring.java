class Solution {
    public int maxRepOpt1(String text) {
        int n = text.length();
        int[] freq = new int[26];

        for (char c : text.toCharArray()) {
            freq[c - 'a']++;
        }

        int ans = 0;
        
        for (char ch = 'a'; ch <= 'z'; ch++) {

            int left = 0;
            int count = 0;

            for (int right = 0; right < n; right++) {

                if (text.charAt(right) == ch) {
                    count++;
                }

                while ((right - left + 1) - count > 1) {
                    if (text.charAt(left) == ch) {
                        count--;
                    }
                    left++;
                }

                int windowLength = right - left + 1;

                ans = Math.max(ans,
                    Math.min(windowLength, freq[ch - 'a']));
            }
        }

        return ans;
    }
}
