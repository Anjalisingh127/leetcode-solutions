class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int n = arr.length;

        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        if (totalSum % 3 != 0) {
            return false;
        }

        int target = totalSum / 3;

        int sum1 = 0;

        for (int i = 0; i < n - 2; i++) {
            sum1 += arr[i];

            if (sum1 == target) {

                int sum2 = 0;

                for (int j = i + 1; j < n - 1; j++) {
                    sum2 += arr[j];

                    if (sum2 == target) {
                        int sum3 = totalSum - sum1 - sum2;

                        if (sum3 == target) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}
