class Solution {
    public String largestOddNumber(String num) {
        StringBuilder sb = new StringBuilder();
        String ans = "";

        for (int i = 0; i < num.length(); i++) {

            sb.append(num.charAt(i));

            int digit = num.charAt(i) - '0';

            if (digit % 2 != 0) {
                ans = sb.toString();
            }
        }

        return ans;
    }
}
