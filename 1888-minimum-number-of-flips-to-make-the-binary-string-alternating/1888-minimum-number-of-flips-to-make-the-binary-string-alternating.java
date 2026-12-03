class Solution {
    public int minFlips(String s) {
        int n = s.length();

        int flips1 = 0;
        int flips2 = 0;
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < 2 * n; i++) {

            char ch = s.charAt(i % n);

            char expected1 = (i % 2 == 0) ? '0' : '1';
            char expected2 = (i % 2 == 0) ? '1' : '0';

            if (ch != expected1) flips1++;
            if (ch != expected2) flips2++;

            if (i >= n) {
                char old = s.charAt((i - n) % n);

                char oldExpected1 =
                    ((i - n) % 2 == 0) ? '0' : '1';

                char oldExpected2 =
                    ((i - n) % 2 == 0) ? '1' : '0';

                if (old != oldExpected1) flips1--;
                if (old != oldExpected2) flips2--;
            }

            if (i >= n - 1) {
                ans = Math.min(ans, Math.min(flips1, flips2));
            }
        }

        return ans;
    }
}
