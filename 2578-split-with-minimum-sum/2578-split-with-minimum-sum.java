class Solution {
    public int splitNum(int num) {
        String s = String.valueOf(num);
        char[] digits = s.toCharArray();

        Arrays.sort(digits);

        int minSum = Integer.MAX_VALUE;

        do {
            int num1 = 0;
            int num2 = 0;

            for (int i = 0; i < digits.length; i++) {
                if (i % 2 == 0) {
                    num1 = num1 * 10 + (digits[i] - '0');
                } else {
                    num2 = num2 * 10 + (digits[i] - '0');
                }
            }

            minSum = Math.min(minSum, num1 + num2);

        } while (nextPermutation(digits));

        return minSum;
    }

    private boolean nextPermutation(char[] a) {
        int i = a.length - 2;

        while (i >= 0 && a[i] >= a[i + 1]) {
            i--;
        }

        if (i < 0) return false;

        int j = a.length - 1;

        while (a[j] <= a[i]) {
            j--;
        }

        char temp = a[i];
        a[i] = a[j];
        a[j] = temp;

        int left = i + 1;
        int right = a.length - 1;

        while (left < right) {
            temp = a[left];
            a[left] = a[right];
            a[right] = temp;

            left++;
            right--;
        }

        return true;
    }
}
