class Solution {
    public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;
        int L = word.length();

        if (L > m * n) {
            return false;
        }

        int[] freq = new int[128];

        for (char[] row : board) {
            for (char c : row) {
                freq[c]++;
            }
        }

        int[] required = new int[128];

        for (char c : word.toCharArray()) {
            required[c]++;

            if (required[c] > freq[c]) {
                return false;
            }
        }

        if (freq[word.charAt(0)] >
            freq[word.charAt(L - 1)]) {

            word = new StringBuilder(word)
                    .reverse().toString();
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (board[i][j] == word.charAt(0) &&
                    dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word,
                        int i, int j, int index) {

        if (index == word.length()) {
            return true;
        }

        if (i < 0 || j < 0 ||
            i >= board.length ||
            j >= board[0].length ||
            board[i][j] != word.charAt(index)) {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#';

        boolean found =
            dfs(board, word, i + 1, j, index + 1) ||
            dfs(board, word, i - 1, j, index + 1) ||
            dfs(board, word, i, j + 1, index + 1) ||
            dfs(board, word, i, j - 1, index + 1);

        board[i][j] = temp;

        return found;
    }
}
