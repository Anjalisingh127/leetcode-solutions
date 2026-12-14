class Solution {
    public String maximumOddBinaryNumber(String s) {
        int ones = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
        }

        char[] ans = new char[n];

        for (int i = 0; i < ones - 1; i++) {
            ans[i] = '1';
        }

        for (int i = ones - 1; i < n - 1; i++) {
            ans[i] = '0';
        }

        ans[n - 1] = '1';

        return new String(ans);
    }
}