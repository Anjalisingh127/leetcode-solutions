class Solution {
    public String largestOddNumber(String num) {
        String ans = "";

        for (int i = 0; i < num.length(); i++) {

            String sub = num.substring(0, i + 1);

            int lastDigit = num.charAt(i) - '0';

            if (lastDigit % 2 != 0) {
                if (sub.length() > ans.length()) {
                    ans = sub;
                }
            }
        }

        return ans;
    }
}
