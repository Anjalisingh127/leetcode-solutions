class Solution {
    public int distMoney(int money, int children) {

        if (money < children) {
            return -1;
        }

        money -= children;

        int count = 0;

        while (money >= 7 && children > 0) {
            money -= 7;
            children--;
            count++;
        }

        if (children == 0 && money > 0) {
            count--;
        }

        if (children == 1 && money == 3) {
            count--;
        }

        return count;
    }
}