class Solution {
    public int distMoney(int money, int children) {

        for (int count = children; count >= 0; count--) {

            int remainingChildren = children - count;
            int remainingMoney = money - (count * 8);

            if (remainingMoney < remainingChildren) {
                continue;
            }

            if (remainingChildren == 0) {
                if (remainingMoney == 0) {
                    return count;
                }
                continue;
            }

            if (remainingChildren == 1 && remainingMoney == 4) {
                continue;
            }

            return count;
        }

        return -1;
    }
}