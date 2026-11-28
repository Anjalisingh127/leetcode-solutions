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

        int n = s.length();
        int consecutive = 0;

        for (int i = 0; i < n; i++) {

            if (i > 0 && s.charAt(i) == s.charAt(i - 1)) {
                consecutive++;
            } else {
                consecutive = 1;
            }

            if (consecutive >= len) {

                count[s.charAt(i) - 'a']++;

                if (count[s.charAt(i) - 'a'] >= 3) {
                    return true;
                }
            }
        }

        return false;
    }
}
