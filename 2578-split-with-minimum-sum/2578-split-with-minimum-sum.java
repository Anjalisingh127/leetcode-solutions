class Solution {
    public int splitNum(int num) {
        int[] freq = new int[10];

        while (num > 0) {
            freq[num % 10]++;
            num /= 10;
        }

        int num1 = 0;
        int num2 = 0;
        boolean turn = true;

        for (int i = 0; i <= 9; i++) {
            while (freq[i] > 0) {
                if (turn) {
                    num1 = num1 * 10 + i;
                } else {
                    num2 = num2 * 10 + i;
                }

                turn = !turn;
                freq[i]--;
            }
        }

        return num1 + num2;
    }
}
