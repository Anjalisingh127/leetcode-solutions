class Solution {
    public int minimumMoves(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int moves = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'X') {
                moves++;

                for (int j = i; j < Math.min(i + 3, n); j++) {
                    arr[j] = 'O';
                }

                i += 2;
            }
        }

        return moves;
    }
}
