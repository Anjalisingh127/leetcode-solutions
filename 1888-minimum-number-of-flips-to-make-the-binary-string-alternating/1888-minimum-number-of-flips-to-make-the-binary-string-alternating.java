class Solution {
    public int minFlips(String s) {
        int n = s.length();

        String str = s + s;

        int ans = Integer.MAX_VALUE;
        int flips1 = 0;
        int flips2 = 0;

        for (int i = 0; i < 2 * n; i++) {

            char expected1 = (i % 2 == 0) ? '0' : '1';
            char expected2 = (i % 2 == 0) ? '1' : '0';

            if (str.charAt(i) != expected1) {
                flips1++;
            }

            if (str.charAt(i) != expected2) {
                flips2++;
            }

            if (i >= n) {
                char oldExpected1 = ((i - n) % 2 == 0) ? '0' : '1';
                char oldExpected2 = ((i - n) % 2 == 0) ? '1' : '0';

                if (str.charAt(i - n) != oldExpected1) {
                    flips1--;
                }

                if (str.charAt(i - n) != oldExpected2) {
                    flips2--;
                }
            }

            if (i >= n - 1) {
                ans = Math.min(ans, Math.min(flips1, flips2));
            }
        }

        return ans;
    }
}
