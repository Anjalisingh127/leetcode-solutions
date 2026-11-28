class Solution {
    public int maximumLength(String s) {

        int left = 1;
        int right = s.length();
        int ans = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (check(s, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return ans;
    }

    private boolean check(String s, int len) {

        int[] count = new int[26];

        for (int i = 0; i <= s.length() - len; i++) {

            char ch = s.charAt(i);

            boolean special = true;

            for (int j = i; j < i + len; j++) {

                if (s.charAt(j) != ch) {
                    special = false;
                    break;
                }
            }

            if (special) {
                count[ch - 'a']++;

                if (count[ch - 'a'] >= 3) {
                    return true;
                }
            }
        }

        return false;
    }
}
