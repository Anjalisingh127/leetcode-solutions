class Solution {
    public int maximumSwap(int num) {

        char[] digits = String.valueOf(num).toCharArray();

        int n = digits.length;

        for (int i = 0; i < n; i++) {

            int maxIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (digits[j] >= digits[maxIndex]) {
                    maxIndex = j;
                }
            }

            if (digits[maxIndex] > digits[i]) {

                char temp = digits[i];
                digits[i] = digits[maxIndex];
                digits[maxIndex] = temp;

                break;
            }
        }

        return Integer.parseInt(new String(digits));
    }
}
