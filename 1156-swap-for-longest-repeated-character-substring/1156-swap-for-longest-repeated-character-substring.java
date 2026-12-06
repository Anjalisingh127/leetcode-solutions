class Solution {
    public int maxRepOpt1(String text) {
        int n = text.length();
        int[] freq = new int[26];

        for (char c : text.toCharArray()) {
            freq[c - 'a']++;
        }

        int ans = 0;
        int i = 0;

        while (i < n) {

            int j = i;

            while (j < n && text.charAt(j) == text.charAt(i)) {
                j++;
            }

            int len1 = j - i;

            ans = Math.max(ans,
                Math.min(len1 + 1, freq[text.charAt(i) - 'a']));

            if (j + 1 < n && text.charAt(j) != text.charAt(i)
                    && text.charAt(j + 1) == text.charAt(i)) {

                int k = j + 1;

                while (k < n && text.charAt(k) == text.charAt(i)) {
                    k++;
                }

                int len2 = k - (j + 1);

                ans = Math.max(ans,
                    Math.min(len1 + len2 + 1,
                        freq[text.charAt(i) - 'a']));
            }

            i = j;
        }

        return ans;
    }
}
