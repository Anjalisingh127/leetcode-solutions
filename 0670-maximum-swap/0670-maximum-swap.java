class Solution {
    public int maximumSwap(int num) {

        char[] digits = String.valueOf(num).toCharArray();

        int max = num;
        int n = digits.length;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                char temp = digits[i];
                digits[i] = digits[j];
                digits[j] = temp;

                int current = Integer.parseInt(new String(digits));

                max = Math.max(max, current);

                temp = digits[i];
                digits[i] = digits[j];
                digits[j] = temp;
            }
        }

        return max;
    }
}
