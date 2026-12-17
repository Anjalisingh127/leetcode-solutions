class Solution {
    public int balancedStringSplit(String s) {
        int count = 0;
        int n = s.length();

        int start = 0;

        while (start < n) {
            int L = 0;
            int R = 0;

            for (int end = start; end < n; end++) {

                if (s.charAt(end) == 'L') {
                    L++;
                } else {
                    R++;
                }

                if (L == R) {
                    count++;
                    start = end + 1;
                    break;
                }
            }
        }

        return count;
    }
}